package dev.morphe.semantic.exception.context;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when no semantic expression result is found for a given expression node.
 */
public final class ExpressionResultNotFoundException extends SemanticException {

  /**
   * Creates a new expression result not found exception.
   */
  public ExpressionResultNotFoundException() {
    super("No semantic result found for expression");
  }
}