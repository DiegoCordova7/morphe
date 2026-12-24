package dev.morphe.runtime.exception.type;

import dev.morphe.runtime.exception.MorpheRuntimeException;

/**
 * Base exception for errors involving Morphe runtime types.
 *
 * <p>This exception represents failures related to type validation,
 * compatibility, or type constraints enforced by the Morphe runtime.</p>
 */
public abstract class TypeException extends MorpheRuntimeException {

  /**
   * Creates a type-related exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected TypeException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates a type-related exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected TypeException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}