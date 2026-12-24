package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.ast.type.IASTType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.CallOpCode;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.expression.MissingParameterSymbolException;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.symbol.Symbol;

import java.util.List;

/**
 * Compiles lambda expressions into executable bytecode functions and closure instances,
 * managing entry points, parameter slot allocations, and closure captures.
 */
public final class LambdaExpressionCompiler {

  /**
   * The compiler type resolver used to resolve function types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * The expression visitor used to compile lambda body expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new lambda expression compiler with the specified type resolver and expression visitor.
   *
   * @param typeResolver the compiler type resolver used to resolve function types
   * @param expressionVisitor the expression visitor used to compile lambda body expressions
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public LambdaExpressionCompiler(CompilerTypeResolver typeResolver, CompilerExpressionVisitor expressionVisitor) {
    if (typeResolver == null) throw new NullTypeResolverException();
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.typeResolver = typeResolver;
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified lambda expression within the given function context.
   *
   * @param expression the lambda expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(LambdaExpression expression, CompilerFunctionContext context) {
    CompilerContext compiler = context.compiler();
    BytecodeBuilder builder = compiler.builder();
    Label entryPoint = builder.createLabel();
    Label afterLambda = builder.createLabel();
    builder.emit(ControlOpCode.JMP, afterLambda);
    IASTType semanticType = context.compiler()
        .semantic()
        .expressionResult(expression)
        .type();
    FunctionBytecodeType functionType = (FunctionBytecodeType) typeResolver.resolve(semanticType);
    int functionIndex = builder.function("<lambda>", functionType, entryPoint);
    CompilerFunctionContext functionContext = new CompilerFunctionContext(compiler, context);
    List<Symbol> parameterSymbols = compiler.semantic().parameterSymbols(expression);
    for (Symbol parameterSymbol : parameterSymbols) {
      if (parameterSymbol == null) throw new MissingParameterSymbolException();
      functionContext.allocateSlot(parameterSymbol);
    }
    builder.mark(entryPoint);
    expression.body().accept(expressionVisitor, functionContext);
    builder.emit(CallOpCode.RETURN);
    builder.completeFunction(functionIndex, functionContext.captures());
    builder.mark(afterLambda);
    builder.emit(CallOpCode.CREATE_CLOSURE, functionIndex);
    return null;
  }
}