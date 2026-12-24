package dev.morphe.runtime.exception.value;

import dev.morphe.runtime.exception.MorpheRuntimeException;

/**
 * Base exception for errors involving Morphe runtime values.
 *
 * <p>This exception represents failures related to the validation,
 * construction, or handling of runtime values.</p>
 */
public abstract class ValueException extends MorpheRuntimeException {

  /**
   * Creates a value-related exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ValueException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates a value-related exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected ValueException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}