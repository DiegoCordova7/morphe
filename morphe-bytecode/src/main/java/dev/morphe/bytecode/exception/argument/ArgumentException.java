package dev.morphe.bytecode.exception.argument;

import dev.morphe.bytecode.exception.BytecodeException;

/**
 * Base exception for errors involving invalid arguments provided
 * to bytecode operations or components.
 */
public abstract class ArgumentException extends BytecodeException {

  /**
   * Creates an argument-related exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ArgumentException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates an argument-related exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ArgumentException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}