package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.IfExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;

/**
 * Compiles conditional if expressions into bytecode instructions,
 * managing conditional branching between the then and else branches.
 */
public final class IfExpressionCompiler {

  /**
   * The expression visitor used to compile condition and branch expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new if expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile condition and branch expressions
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public IfExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified if expression within the given function context.
   *
   * @param expression the if expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(IfExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    Label elseLabel = builder.createLabel();
    Label endLabel = builder.createLabel();
    expression.condition().accept(expressionVisitor, context);
    builder.emit(ControlOpCode.JMP_IF_FALSE, elseLabel);
    expression.thenBranch().accept(expressionVisitor, context);
    builder.emit(ControlOpCode.JMP, endLabel);
    builder.mark(elseLabel);
    expression.elseBranch().accept(expressionVisitor, context);
    builder.mark(endLabel);
    return null;
  }
}