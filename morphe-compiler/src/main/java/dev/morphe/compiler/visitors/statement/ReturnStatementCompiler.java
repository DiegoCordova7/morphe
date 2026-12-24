package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.ReturnStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.CallOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.visitors.CompilerDispatch;

/**
 * Compiles return statements into bytecode instructions,
 * evaluating return values if present and emitting function return opcodes.
 */
public final class ReturnStatementCompiler {

  /**
   * Compiles the specified return statement within the given function context.
   *
   * @param statement the return statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(ReturnStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    if (statement.value() != null) statement.value().accept(dispatch.expressions(), context);
    builder.emit(CallOpCode.RETURN);
    return null;
  }
}