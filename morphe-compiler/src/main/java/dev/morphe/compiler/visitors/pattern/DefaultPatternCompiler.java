package dev.morphe.compiler.visitors.pattern;

import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerPatternContext;

/**
 * Compiles default fallback patterns in pattern matching constructs into bytecode instructions,
 * emitting an unconditional jump to the matched target label.
 */
public final class DefaultPatternCompiler {

  /**
   * Compiles the default pattern within the given pattern compilation context.
   *
   * @param context the pattern compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(CompilerPatternContext context) {
    context.function()
        .compiler()
        .builder()
        .emit(ControlOpCode.JMP, context.matched());
    return null;
  }
}