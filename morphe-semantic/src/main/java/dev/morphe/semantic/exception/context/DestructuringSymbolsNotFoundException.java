package dev.morphe.semantic.exception.context;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when no semantic symbols are found for a destructuring statement.
 */
public final class DestructuringSymbolsNotFoundException extends SemanticException {

  /**
   * Creates a new destructuring symbols not found exception.
   */
  public DestructuringSymbolsNotFoundException() {
    super("No semantic symbols found for destructuring statement");
  }
}