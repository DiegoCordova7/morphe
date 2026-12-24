package dev.morphe.runtime.exception.field;

/**
 * Thrown when a required field declared by a Morphe composite type
 * is missing from a composite value.
 */
public final class MissingFieldException extends FieldException {

  /**
   * Creates an exception for a missing required field.
   *
   * @param fieldName the name of the missing field
   * @param typeName the name of the type declaring the field
   */
  public MissingFieldException(String fieldName, String typeName) {
    super("Missing field '%s' for type '%s'", fieldName, typeName);
  }

  /**
   * Creates an exception for a missing required field
   * with an underlying cause.
   *
   * @param cause the underlying cause
   * @param fieldName the name of the missing field
   * @param typeName the name of the type declaring the field
   */
  public MissingFieldException(Throwable cause, String fieldName, String typeName) {
    super(cause, "Missing field '%s' for type '%s'", fieldName, typeName);
  }
}