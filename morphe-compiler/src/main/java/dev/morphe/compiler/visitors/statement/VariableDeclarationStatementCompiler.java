package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.VariableDeclarationStatement;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles variable declaration statements into bytecode instructions,
 * allocating local slots, declaring scope variables, and compiling initializers if present.
 */
public final class VariableDeclarationStatementCompiler {

  /**
   * Compiles the specified variable declaration statement within the given function context.
   *
   * @param statement the variable declaration statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(VariableDeclarationStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    Symbol symbol = context.compiler()
        .semantic()
        .symbol(statement);
    int slot = context.allocateSlot(symbol);
    context.compiler().builder().emit(ScopeOpCode.DECLARE, slot);
    if (statement.initializer() != null) {
      statement.initializer().accept(dispatch.expressions(), context);
      context.compiler().builder().emit(ScopeOpCode.STORE, slot);
    }
    return null;
  }
}