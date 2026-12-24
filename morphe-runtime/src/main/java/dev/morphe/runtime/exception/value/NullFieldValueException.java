package dev.morphe.runtime.exception.value;

import dev.morphe.runtime.type.composite.FieldType;

/**
 * Thrown when a composite field is explicitly assigned a null value.
 *
 * <p>Field values in the Morphe runtime must provide a valid runtime
 * value accepted by their declared {@link FieldType}.</p>
 */
public final class NullFieldValueException extends ValueException {

  /**
   * Creates an exception for a null value assigned to the given field.
   *
   * @param field the field whose value is null
   */
  public NullFieldValueException(FieldType field) {
    super("Value for field '%s' cannot be null", field.name());
  }

  /**
   * Creates an exception for a null value assigned to the given field.
   *
   * @param cause the underlying cause
   * @param field the field whose value is null
   */
  public NullFieldValueException(Throwable cause, FieldType field) {
    super(cause, "Value for field '%s' cannot be null", field.name());
  }
}