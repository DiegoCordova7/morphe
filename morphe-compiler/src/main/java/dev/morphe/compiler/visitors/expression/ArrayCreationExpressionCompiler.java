package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.ArrayCreationExpression;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.ArrayOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.semantic.result.ExpressionResult;

/**
 * Compiles array creation expressions into bytecode instructions,
 * evaluating dimension sizes and emitting multi-dimensional array allocation opcodes.
 */
public final class ArrayCreationExpressionCompiler {

  /**
   * The expression visitor used to compile dimension expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * The compiler type resolver used to resolve array types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new array creation expression compiler with the specified expression visitor and type resolver.
   *
   * @param expressionVisitor the expression visitor used to compile dimension expressions
   * @param typeResolver the compiler type resolver used to resolve array types
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public ArrayCreationExpressionCompiler(CompilerExpressionVisitor expressionVisitor, CompilerTypeResolver typeResolver) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    if (typeResolver == null) throw new NullTypeResolverException();
    this.expressionVisitor = expressionVisitor;
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified array creation expression within the given function context.
   *
   * @param expression the array creation expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(ArrayCreationExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    IBytecodeType arrayType = resolveArrayType(expression, context);
    int arrayTypeIndex = builder.type(arrayType);
    expression.dimensions().forEach(dimension -> dimension.accept(expressionVisitor, context));
    builder.emit(ArrayOpCode.ARRAY_NEW_MULTI, arrayTypeIndex, expression.dimensions().size());
    return null;
  }

  /**
   * Resolves the bytecode array type corresponding to the given array creation expression.
   *
   * @param expression the array creation expression
   * @param context the function compilation context
   * @return the resolved bytecode array type
   */
  private IBytecodeType resolveArrayType(ArrayCreationExpression expression, CompilerFunctionContext context) {
    ExpressionResult result = context.compiler()
        .semantic()
        .expressionResult(expression);
    return typeResolver.resolve(result.type());
  }
}