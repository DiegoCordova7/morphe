package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.BinaryExpression;
import dev.morphe.ast.operator.BinaryOperator;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.CompositeOpCode;
import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.operator.BinaryOpCodeResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles binary expressions into bytecode instructions,
 * evaluating left and right operands and emitting the resolved operation code.
 */
public final class BinaryExpressionCompiler {

  /** The expression visitor used to compile operand expressions. */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * The compiler type resolver used to resolve composite types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new binary expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile operand expressions
   * @param typeResolver the compiler type resolver used to resolve composite types
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public BinaryExpressionCompiler(CompilerExpressionVisitor expressionVisitor, CompilerTypeResolver typeResolver) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    if (typeResolver == null) throw new NullTypeResolverException();
    this.expressionVisitor = expressionVisitor;
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified binary expression within the given function context.
   *
   * @param expression the binary expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(BinaryExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    if (expression.operator() == BinaryOperator.IS) {
      expression.left().accept(expressionVisitor, context);
      Symbol rightSymbol = context.compiler().semantic().symbol(expression.right());
      IBytecodeType bytecodeType = typeResolver.resolve(rightSymbol.type());
      int traitTypeIndex = builder.type(bytecodeType);
      builder.emit(CompositeOpCode.TRAIT_SATISFIES, traitTypeIndex);
      return null;
    }
    expression.left().accept(expressionVisitor, context);
    expression.right().accept(expressionVisitor, context);
    IOpCode opcode = BinaryOpCodeResolver.resolve(expression.operator());
    builder.emit(opcode);
    return null;
  }
}