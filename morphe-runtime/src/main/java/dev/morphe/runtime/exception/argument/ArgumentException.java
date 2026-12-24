package dev.morphe.runtime.exception.argument;

import dev.morphe.runtime.exception.MorpheRuntimeException;

/**
 * Base exception for errors involving invalid arguments provided
 * to Morphe runtime operations.
 *
 * <p>This exception represents failures caused by arguments that
 * violate the requirements of a Morphe runtime operation or component.</p>
 */
public abstract class ArgumentException extends MorpheRuntimeException {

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