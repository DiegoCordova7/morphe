package dev.morphe.semantic.exception.type;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Abstract base class for semantic exceptions related to type resolution failures
 * during compilation and analysis.
 */
public abstract class TypeResolutionException extends SemanticException {

  /**
   * Creates a new type resolution exception with the specified detail message.
   *
   * @param message the detail message explaining the resolution error
   */
  protected TypeResolutionException(String message) {
    super(message);
  }
}