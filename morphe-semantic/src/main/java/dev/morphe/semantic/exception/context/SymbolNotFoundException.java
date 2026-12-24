package dev.morphe.semantic.exception.context;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when no semantic symbol is found for a given AST node.
 */
public final class SymbolNotFoundException extends SemanticException {

  /**
   * Creates a new symbol not found exception.
   */
  public SymbolNotFoundException() {
    super("No semantic symbol found for AST node");
  }
}