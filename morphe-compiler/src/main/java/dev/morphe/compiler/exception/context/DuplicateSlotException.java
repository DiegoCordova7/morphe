package dev.morphe.compiler.exception.context;

import dev.morphe.semantic.symbol.Symbol;

/**
 * Thrown to indicate that an attempt was made to allocate a local variable slot
 * for a symbol that already has an assigned slot.
 */
public final class DuplicateSlotException extends CompilerContextException {

  /**
   * Constructs a new duplicate slot exception for the specified symbol.
   *
   * @param symbol the symbol that already possesses an allocated slot
   */
  public DuplicateSlotException(Symbol symbol) {
    super("Symbol already has an allocated slot: %s", symbol);
  }
}