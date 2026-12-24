package dev.morphe.compiler.exception.context;

import dev.morphe.semantic.symbol.Symbol;

/**
 * Thrown to indicate that a local variable slot could not be found for the specified symbol.
 */
public final class SlotNotFoundException extends CompilerContextException {

  /**
   * Constructs a new slot not found exception for the specified symbol.
   *
   * @param symbol the symbol lacking an assigned local slot
   */
  public SlotNotFoundException(Symbol symbol) {
    super("Symbol has no assigned slot: %s", symbol);
  }
}