package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.AttemptExpression;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.ast.statement.IStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.program.BytecodeErrorKind;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.visitors.CompilerDispatch;

import java.util.List;

/**
 * Compiles error handling attempt expressions into bytecode instructions,
 * managing try-catch-like attempt regions, error handlers, and fallback blocks.
 */
public final class AttemptExpressionCompiler {

  /**
   * Compiles the specified attempt expression within the given function context.
   *
   * @param expression the attempt expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(AttemptExpression expression, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    Label startLabel = builder.createLabel();
    Label endLabel = builder.createLabel();
    Label fallbackLabel = builder.createLabel();
    Label finishLabel = builder.createLabel();
    int regionIndex = builder.reserveAttempt(startLabel, endLabel, fallbackLabel);
    builder.mark(startLabel);
    compileResultBlock(expression.body(), context);
    builder.emit(ControlOpCode.JMP, finishLabel);
    builder.mark(endLabel);
    for (AttemptExpression.ErrorHandler handler : expression.handlers()) {
      Label handlerLabel = builder.createLabel();
      BytecodeErrorKind errorKind = resolveErrorKind(handler);
      builder.addErrorHandler(regionIndex, errorKind, handlerLabel);
      builder.mark(handlerLabel);
      handler.action().accept(dispatch.statements(), context);
      builder.emit(ControlOpCode.JMP, fallbackLabel);
    }
    builder.mark(fallbackLabel);
    expression.fallback().accept(dispatch.expressions(), context);
    builder.mark(finishLabel);
    builder.completeAttemptRegion(regionIndex);
    return null;
  }

  /**
   * Compiles the main result block of an attempt expression, treating the final expression statement
   * as a value-producing expression if applicable.
   *
   * @param block the block statement containing the statements to compile
   * @param context the function compilation context
   */
  private void compileResultBlock(BlockStatement block, CompilerFunctionContext context) {
    List<IStatement> statements = block.statements();
    statements.forEach(statement -> statement.accept(context.compiler().dispatch().statements(), context));
    IStatement last = statements.get(statements.size() - 1);
    if (last instanceof ExpressionStatement expressionStatement) {
      expressionStatement.expression().accept(context.compiler().dispatch().expressions(), context);
      return;
    }
    last.accept(context.compiler().dispatch().statements(), context);
  }

  /**
   * Resolves the bytecode error kind corresponding to the given error handler.
   *
   * @param handler the error handler containing the AST error type
   * @return the corresponding bytecode error kind
   */
  private BytecodeErrorKind resolveErrorKind(AttemptExpression.ErrorHandler handler) {
    return switch (handler.errorType().errorKind()) {
      case DIVISION_BY_ZERO -> BytecodeErrorKind.DIVISION_BY_ZERO;
      case MODULO_BY_ZERO -> BytecodeErrorKind.MODULO_BY_ZERO;
      case INVALID_ARRAY_INDEX -> BytecodeErrorKind.INVALID_ARRAY_INDEX;
    };
  }
}