package dev.morphe.runtime.exception.field;

import dev.morphe.runtime.exception.MorpheRuntimeException;

/**
 * Base exception for errors involving fields in the Morphe runtime.
 *
 * <p>This exception represents failures related to field resolution,
 * validation, or access within composite types and values.</p>
 */
public abstract class FieldException extends MorpheRuntimeException {

  /**
   * Creates a field-related exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected FieldException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates a field-related exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected FieldException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}