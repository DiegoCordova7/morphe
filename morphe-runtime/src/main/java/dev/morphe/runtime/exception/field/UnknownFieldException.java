package dev.morphe.runtime.exception.field;

/**
 * Thrown when a field is requested or provided that is not declared
 * by the corresponding Morphe composite type.
 */
public final class UnknownFieldException extends FieldException {

  /**
   * Creates an exception for an unknown field.
   *
   * @param fieldName the name of the unknown field
   * @param typeName the name of the type that does not declare the field
   */
  public UnknownFieldException(String fieldName, String typeName) {
    super("Unknown field '%s' for type '%s'", fieldName, typeName);
  }

  /**
   * Creates an exception for an unknown field
   * with an underlying cause.
   *
   * @param cause the underlying cause
   * @param fieldName the name of the unknown field
   * @param typeName the name of the type that does not declare the field
   */
  public UnknownFieldException(Throwable cause, String fieldName, String typeName) {
    super(cause, "Unknown field '%s' for type '%s'", fieldName, typeName);
  }
}