package dev.morphe.compiler.context;

import dev.morphe.bytecode.builder.Label;
import dev.morphe.compiler.exception.context.NegativeSubjectSlotException;
import dev.morphe.compiler.exception.context.NullFunctionContextException;
import dev.morphe.compiler.exception.context.NullLabelException;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Maintains the compilation state and control flow labels during pattern matching.
 */
public final class CompilerPatternContext {

  /**
   * The enclosing function compilation context.
   */
  private final CompilerFunctionContext function;

  /**
   * The local slot index holding the subject value being matched.
   */
  private final int subjectSlot;

  /**
   * The label to jump to when pattern matching succeeds.
   */
  private final Label matched;

  /**
   * The label to jump to when pattern matching fails.
   */
  private final Label failed;

  /**
   * Creates a new compiler pattern context with the specified function context, subject slot, and control flow labels.
   *
   * @param function the enclosing function compilation context
   * @param subjectSlot the local slot index holding the subject value being matched
   * @param matched the label to jump to when pattern matching succeeds
   * @param failed the label to jump to when pattern matching fails
   * @throws NullFunctionContextException if {@code function} is {@code null}
   * @throws NegativeSubjectSlotException if {@code subjectSlot} is negative
   * @throws NullLabelException if {@code matched} or {@code failed} is {@code null}
   */
  public CompilerPatternContext(CompilerFunctionContext function, int subjectSlot, Label matched, Label failed) {
    if (function == null) throw new NullFunctionContextException();
    if (subjectSlot < 0) throw new NegativeSubjectSlotException(subjectSlot);
    if (matched == null) throw new NullLabelException("matched");
    if (failed == null) throw new NullLabelException("failed");
    this.function = function;
    this.subjectSlot = subjectSlot;
    this.matched = matched;
    this.failed = failed;
  }

  /**
   * Returns the enclosing function compilation context.
   *
   * @return the function context
   */
  public CompilerFunctionContext function() {
    return function;
  }

  /**
   * Returns the local slot index holding the subject value being matched.
   *
   * @return the subject slot index
   */
  public int subjectSlot() {
    return subjectSlot;
  }

  /**
   * Returns the label to jump to when pattern matching succeeds.
   *
   * @return the success label
   */
  public Label matched() {
    return matched;
  }

  /**
   * Returns the label to jump to when pattern matching fails.
   *
   * @return the failure label
   */
  public Label failed() {
    return failed;
  }

  /**
   * Allocates a new local variable slot within the enclosing function context.
   *
   * @param symbol the symbol to allocate a slot for
   * @return the assigned slot index
   */
  public int allocateSlot(Symbol symbol) {
    return function.allocateSlot(symbol);
  }

  /**
   * Retrieves the local slot index assigned to the specified symbol.
   *
   * @param symbol the symbol to look up
   * @return the assigned slot index
   */
  public int slot(Symbol symbol) {
    return function.slot(symbol);
  }

  /**
   * Captures an outer scope symbol for use inside closures within pattern bindings.
   *
   * @param symbol the symbol to capture
   * @return the capture definition index
   */
  public int capture(Symbol symbol) {
    return function.capture(symbol);
  }
}