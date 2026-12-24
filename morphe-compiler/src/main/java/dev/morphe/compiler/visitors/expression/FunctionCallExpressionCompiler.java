package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.FunctionCallExpression;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.bytecode.instructions.opcodes.CallOpCode;
import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.context.FunctionNotFoundException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles function call expressions into bytecode instructions,
 * handling native function invocations, direct function calls by index,
 * and indirect closure or variable function calls.
 */
public final class FunctionCallExpressionCompiler {

  /**
   * The expression visitor used to compile function arguments.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * Creates a new function call expression compiler with the specified expression visitor.
   *
   * @param expressionVisitor the expression visitor used to compile function arguments
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   */
  public FunctionCallExpressionCompiler(CompilerExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Compiles the specified function call expression within the given function context.
   *
   * @param expression the function call expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(FunctionCallExpression expression, CompilerFunctionContext context) {
    Symbol symbol = context.compiler().semantic().symbol(expression.function());
    if (symbol.nativeFunction()) {
      for (IExpression argument : expression.arguments()) argument.accept(expressionVisitor, context);
      IOpCode opcode = context.compiler().nativeInstructions().resolve(symbol.name());
      context.compiler().builder().emit(opcode);
      return null;
    }
    int functionIndex  = 0;
    try {
      functionIndex = context.compiler().functionIndex(symbol);
    } catch (FunctionNotFoundException e) {
      for (IExpression argument : expression.arguments()) argument.accept(expressionVisitor, context);
      int slot = context.slot(symbol);
      context.compiler().builder().emit(ScopeOpCode.LOAD, slot);
      context.compiler().builder().emit(CallOpCode.CALL_VALUE);
    }
    for (IExpression argument : expression.arguments()) argument.accept(expressionVisitor, context);
    context.compiler().builder().emit(CallOpCode.CALL, functionIndex, expression.arguments().size());
    return null;
  }
}