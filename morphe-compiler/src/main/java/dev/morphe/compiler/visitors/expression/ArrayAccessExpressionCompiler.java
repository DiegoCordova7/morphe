package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.ArrayAccessExpression;
import dev.morphe.bytecode.instructions.opcodes.ArrayOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;

/**
 * Compiles array element access expressions into bytecode instructions,
 * evaluating the target array and index expressions before emitting an array get operation.
 */
public final class ArrayAccessExpressionCompiler {

  /**
   * The expression visitor used to compile sub-expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new array access expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile sub-expressions
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public ArrayAccessExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified array access expression within the given function context.
   *
   * @param expression the array access expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(ArrayAccessExpression expression, CompilerFunctionContext context) {
    expression.array().accept(expressionVisitor, context);
    expression.index().accept(expressionVisitor, context);
    context.compiler()
        .builder()
        .emit(ArrayOpCode.ARRAY_GET);
    return null;
  }
}