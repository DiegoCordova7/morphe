package dev.morphe.compiler.exception.context;

import dev.morphe.semantic.symbol.Symbol;

/**
 * Thrown to indicate that a symbol cannot be resolved or accessed from any enclosing function scope.
 */
public final class SymbolNotAvailableException extends CompilerContextException {

  /**
   * Constructs a new symbol not available exception for the specified symbol.
   *
   * @param symbol the unavailable symbol
   */
  public SymbolNotAvailableException(Symbol symbol) {
    super("Symbol is not available from an enclosing function: %s", symbol);
  }
}