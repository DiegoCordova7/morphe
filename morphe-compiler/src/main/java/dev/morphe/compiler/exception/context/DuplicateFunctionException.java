package dev.morphe.compiler.exception.context;

import dev.morphe.semantic.symbol.Symbol;

/**
 * Thrown when attempting to register a function symbol that has already been registered.
 */
public final class DuplicateFunctionException extends CompilerContextException {

  /**
   * Creates a duplicate function exception for the specified symbol.
   *
   * @param symbol the already registered function symbol
   */
  public DuplicateFunctionException(Symbol symbol) {
    super("Function symbol already registered: %s", symbol);
  }
}