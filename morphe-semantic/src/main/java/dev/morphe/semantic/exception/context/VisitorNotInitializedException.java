package dev.morphe.semantic.exception.context;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when attempting to access a semantic visitor that has not been initialized.
 */
public final class VisitorNotInitializedException extends SemanticException {

  /**
   * Creates a new visitor not initialized exception.
   */
  public VisitorNotInitializedException() {
    super("Semantic visitor has not been initialized");
  }
}