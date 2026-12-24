package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.FieldAccessExpression;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.instructions.opcodes.ArrayOpCode;
import dev.morphe.bytecode.instructions.opcodes.CompositeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;

/**
 * Compiles field access and array length expressions into bytecode instructions,
 * evaluating the target expression and emitting the appropriate get field or array length opcode.
 */
public final class FieldAccessExpressionCompiler {

  /**
   * The expression visitor used to compile target expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new field access expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile target expressions
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public FieldAccessExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified field access expression within the given function context.
   *
   * @param expression the field access expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(FieldAccessExpression expression, CompilerFunctionContext context) {
    expression.target().accept(expressionVisitor, context);
    if (expression.field().equals("length")) {
      context.compiler()
          .builder()
          .emit(ArrayOpCode.ARRAY_LENGTH);
      return null;
    }
    int fieldConstant = context.compiler()
        .builder()
        .constant(new StringConstant(expression.field()));
    context.compiler()
        .builder()
        .emit(CompositeOpCode.GET_FIELD, fieldConstant);
    return null;
  }
}