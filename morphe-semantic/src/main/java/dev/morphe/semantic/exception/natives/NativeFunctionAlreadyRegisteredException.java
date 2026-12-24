package dev.morphe.semantic.exception.natives;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when attempting to register a native function with a name that is already registered.
 */
public final class NativeFunctionAlreadyRegisteredException extends SemanticException {

  /**
   * Creates a new native function already registered exception with the specified function name.
   *
   * @param name the name of the native function that is already registered
   */
  public NativeFunctionAlreadyRegisteredException(String name) {
    super("Native function already registered: " + name);
  }
}