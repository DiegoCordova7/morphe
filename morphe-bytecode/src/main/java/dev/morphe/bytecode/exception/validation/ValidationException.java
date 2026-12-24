package dev.morphe.bytecode.exception.validation;

import dev.morphe.bytecode.exception.BytecodeException;

/**
 * Base exception for errors involving invalid bytecode structure or
 * definitions.
 */
public abstract class ValidationException extends BytecodeException {

  /**
   * Creates a validation exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ValidationException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates a validation exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ValidationException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}