package dev.morphe.compiler.visitors.statement;

import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;

/**
 * Compiles break control flow statements into bytecode instructions,
 * emitting an unconditional jump to the current loop break label.
 */
public final class BreakStatementCompiler {

  /**
   * Creates a new break statement compiler.
   */
  public BreakStatementCompiler() {}

  /**
   * Compiles a break statement within the given function context.
   *
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(CompilerFunctionContext context) {
    context.compiler()
        .builder()
        .emit(ControlOpCode.JMP, context.breakLabel());
    return null;
  }
}