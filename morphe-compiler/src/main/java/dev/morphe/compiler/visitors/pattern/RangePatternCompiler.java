package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.IPattern;
import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.pattern.RangePattern;
import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.instructions.opcodes.ComparisonOpCode;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.bytecode.instructions.opcodes.StackOpCode;
import dev.morphe.bytecode.constants.IConstant;
import dev.morphe.compiler.constant.CompilerConstantResolver;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.pattern.UnsupportedRangeBoundaryException;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles range matching patterns into bytecode instructions,
 * evaluating lower and upper boundaries against subject values,
 * and managing conditional range checks and branching.
 */
public final class RangePatternCompiler {

  /**
   * Compiles the specified range pattern within the given pattern compilation context.
   *
   * @param pattern the range pattern to compile
   * @param context the pattern compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(RangePattern pattern, CompilerPatternContext context) {
    BytecodeBuilder builder = context.function().compiler().builder();
    builder.emit(ScopeOpCode.LOAD, context.subjectSlot());
    compileBoundary(pattern.start(), context);
    builder.emit(ComparisonOpCode.GTE);
    builder.emit(ControlOpCode.JMP_IF_FALSE, context.failed());
    builder.emit(ScopeOpCode.LOAD, context.subjectSlot());
    compileBoundary(pattern.end(), context);
    builder.emit(ComparisonOpCode.LTE);
    builder.emit(ControlOpCode.JMP_IF_TRUE, context.matched());
    builder.emit(ControlOpCode.JMP, context.failed());
    return null;
  }

  /**
   * Compiles a range boundary pattern (either literal or variable) by pushing or loading its value.
   *
   * @param boundary the range boundary pattern
   * @param context the pattern compilation context
   * @throws UnsupportedRangeBoundaryException if the range boundary type is unsupported
   */
  private void compileBoundary(IPattern boundary, CompilerPatternContext context) {
    BytecodeBuilder builder = context.function().compiler().builder();
    if (boundary instanceof LiteralPattern literal) {
      IConstant constant = CompilerConstantResolver.resolve(literal.value());
      int constantIndex = builder.constant(constant);
      builder.emit(StackOpCode.PUSH, constantIndex);
      return;
    }
    if (boundary instanceof VariablePattern variable) {
      Symbol symbol = context.function().compiler().semantic().symbol(variable);
      int slot = context.slot(symbol);
      builder.emit(ScopeOpCode.LOAD, slot);
      return;
    }
    throw new UnsupportedRangeBoundaryException(boundary.getClass().getSimpleName());
  }
}