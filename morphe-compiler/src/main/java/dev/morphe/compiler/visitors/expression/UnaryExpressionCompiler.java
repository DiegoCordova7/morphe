package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.UnaryExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.operator.UnaryOpCodeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;

/**
 * Compiles unary expressions into bytecode instructions,
 * evaluating the operand expression and emitting the resolved operation code.
 */
public final class UnaryExpressionCompiler {

  /**
   * The expression visitor used to compile operand expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new unary expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile operand expressions
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public UnaryExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified unary expression within the given function context.
   *
   * @param expression the unary expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(UnaryExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    expression.operand().accept(expressionVisitor, context);
    builder.emit(UnaryOpCodeResolver.resolve(expression.operator()));
    return null;
  }
}