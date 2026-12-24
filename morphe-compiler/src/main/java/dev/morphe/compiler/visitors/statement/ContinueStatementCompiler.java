package dev.morphe.compiler.visitors.statement;

import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;

/**
 * Compiles continue control flow statements into bytecode instructions,
 * emitting an unconditional jump to the current loop continue label.
 */
public final class ContinueStatementCompiler {

  /**
   * Creates a new continue statement compiler.
   */
  public ContinueStatementCompiler() {}

  /**
   * Compiles a continue statement within the given function context.
   *
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(CompilerFunctionContext context) {
    context.compiler()
        .builder()
        .emit(ControlOpCode.JMP, context.continueLabel());
    return null;
  }
}