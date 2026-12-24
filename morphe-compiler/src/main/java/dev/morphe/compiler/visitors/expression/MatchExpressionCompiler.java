package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.expression.MatchExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.compiler.visitors.CompilerPatternVisitor;

/**
 * Compiles pattern matching expressions into bytecode instructions,
 * evaluating subject values, executing pattern cases, and managing conditional jumps.
 */
public final class MatchExpressionCompiler {

  /**
   * The expression visitor used to compile subject and result expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new match expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile subject and result expressions
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public MatchExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified match expression within the given function context.
   *
   * @param expression the match expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(MatchExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    CompilerDispatch dispatch = context.compiler().dispatch();
    CompilerPatternVisitor patternVisitor = dispatch.patterns();
    int subjectSlot = context.allocateTemporarySlot();
    builder.emit(ScopeOpCode.DECLARE, subjectSlot);
    expression.value().accept(expressionVisitor, context);
    builder.emit(ScopeOpCode.STORE, subjectSlot);
    expression.value().accept(expressionVisitor, context);
    builder.emit(ScopeOpCode.STORE, subjectSlot);
    Label end = builder.createLabel();
    for (MatchExpression.MatchCase matchCase : expression.cases()) {
      Label matched = builder.createLabel();
      Label failed = builder.createLabel();
      CompilerPatternContext patternContext = new CompilerPatternContext(context, subjectSlot, matched, failed);
      matchCase.pattern().accept(patternVisitor, patternContext);
      builder.mark(matched);
      IExpression result = matchCase.result();
      result.accept(expressionVisitor, context);
      builder.emit(ControlOpCode.JMP, end);
      builder.mark(failed);
    }
    builder.mark(end);
    return null;
  }
}