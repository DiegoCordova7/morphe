package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.ComparisonOpCode;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles variable matching patterns into bytecode instructions,
 * loading subjects and variable slots, comparing equality,
 * and managing conditional branching to matched or failed labels.
 */
public final class VariablePatternCompiler {

  /**
   * Compiles the specified variable pattern within the given pattern compilation context.
   *
   * @param pattern the variable pattern to compile
   * @param context the pattern compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(VariablePattern pattern, CompilerPatternContext context) {
    BytecodeBuilder builder = context.function().compiler().builder();
    Symbol symbol = context.function().compiler().semantic().symbol(pattern);
    int slot = context.slot(symbol);
    builder.emit(ScopeOpCode.LOAD, context.subjectSlot());
    builder.emit(ScopeOpCode.LOAD, slot);
    builder.emit(ComparisonOpCode.EQ);
    builder.emit(ControlOpCode.JMP_IF_TRUE, context.matched());
    builder.emit(ControlOpCode.JMP, context.failed());
    return null;
  }
}