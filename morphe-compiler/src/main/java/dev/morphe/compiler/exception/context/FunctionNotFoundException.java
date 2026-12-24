package dev.morphe.compiler.exception.context;

import dev.morphe.compiler.exception.CompilerException;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Thrown when a requested function symbol cannot be found in the compilation context.
 */
public final class FunctionNotFoundException extends CompilerException {

  /**
   * Constructs a new function not found exception for the given symbol.
   *
   * @param symbol the missing function symbol
   */
  public FunctionNotFoundException(Symbol symbol) {
    super("Function symbol is not registered: " + symbol);
  }
}