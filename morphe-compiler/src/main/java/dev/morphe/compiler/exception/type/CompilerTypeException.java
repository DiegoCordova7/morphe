package dev.morphe.compiler.exception.type;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring during AST type resolution and validation.
 */
public abstract class CompilerTypeException extends CompilerException {

  /**
   * Creates a new compiler type exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerTypeException(String message, Object... args) {
    super(message, args);
  }
}