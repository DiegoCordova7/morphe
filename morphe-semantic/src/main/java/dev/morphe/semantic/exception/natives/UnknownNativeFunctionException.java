package dev.morphe.semantic.exception.natives;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when a requested native function cannot be resolved because it is unknown.
 */
public final class UnknownNativeFunctionException extends SemanticException {

  /**
   * Creates a new unknown native function exception with the specified function name.
   *
   * @param name the name of the unknown native function
   */
  public UnknownNativeFunctionException(String name) {
    super("Unknown native function: " + name);
  }
}