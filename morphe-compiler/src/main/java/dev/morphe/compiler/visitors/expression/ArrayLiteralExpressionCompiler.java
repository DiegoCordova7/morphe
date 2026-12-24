package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.ArrayLiteralExpression;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.IntegerConstant;
import dev.morphe.bytecode.instructions.opcodes.ArrayOpCode;
import dev.morphe.bytecode.instructions.opcodes.StackOpCode;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.result.ExpressionResult;

/**
 * Compiles array literal expressions into bytecode instructions,
 * allocating array instances and initializing their elements sequentially.
 */
public final class ArrayLiteralExpressionCompiler {

  /**
   * The expression visitor used to compile element expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * The compiler type resolver used to resolve array types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new array literal expression compiler with the specified expression visitor and type resolver.
   *
   * @param expressionVisitor the expression visitor used to compile element expressions
   * @param typeResolver the compiler type resolver used to resolve array types
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public ArrayLiteralExpressionCompiler(CompilerExpressionVisitor expressionVisitor, CompilerTypeResolver typeResolver) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    if (typeResolver == null) throw new NullTypeResolverException();
    this.expressionVisitor = expressionVisitor;
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified array literal expression within the given function context.
   *
   * @param expression the array literal expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(ArrayLiteralExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    IBytecodeType arrayType = resolveArrayType(expression, context);
    int arrayTypeIndex = builder.type(arrayType);
    int size = expression.elements().size();
    int sizeIndex = builder.constant(new IntegerConstant(size));
    builder.emit(StackOpCode.PUSH, sizeIndex);
    builder.emit(ArrayOpCode.ARRAY_NEW, arrayTypeIndex);
    for (int index = 0; index < size; index++) {
      IExpression element = expression.elements().get(index);
      builder.emit(StackOpCode.DUP);
      int indexConstant = builder.constant(new IntegerConstant(index));
      builder.emit(StackOpCode.PUSH, indexConstant);
      element.accept(expressionVisitor, context);
      builder.emit(ArrayOpCode.ARRAY_SET);
    }
    return null;
  }

  /**
   * Resolves the bytecode array type corresponding to the given array literal expression.
   *
   * @param expression the array literal expression
   * @param context the function compilation context
   * @return the resolved bytecode array type
   */
  private IBytecodeType resolveArrayType(ArrayLiteralExpression expression, CompilerFunctionContext context) {
    ExpressionResult result = context.compiler()
        .semantic()
        .expressionResult(expression);
    return typeResolver.resolve(result.type());
  }
}