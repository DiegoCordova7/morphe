package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles variable expressions into bytecode instructions,
 * resolving variable symbols and emitting scope load instructions.
 */
public final class VariableExpressionCompiler {

  /**
   * Compiles the specified variable expression within the given function context.
   *
   * @param expression the variable expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(VariableExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    Symbol symbol = context.compiler().semantic().symbol(expression);
    builder.emit(ScopeOpCode.LOAD, context.slot(symbol));
    return null;
  }
}