package dev.morphe.runtime.exception.field;

/**
 * Thrown when multiple fields with the same name are declared
 * within a Morphe composite type.
 */
public final class DuplicateFieldException extends FieldException {

  /**
   * Creates an exception for a duplicate field declaration.
   *
   * @param fieldName the name of the duplicated field
   * @param typeName the name of the type containing the duplicate field
   */
  public DuplicateFieldException(String fieldName, String typeName) {
    super("Duplicate field '%s' in type '%s'", fieldName, typeName);
  }

  /**
   * Creates an exception for a duplicate field declaration
   * with an underlying cause.
   *
   * @param cause the underlying cause
   * @param fieldName the name of the duplicated field
   * @param typeName the name of the type containing the duplicate field
   */
  public DuplicateFieldException(Throwable cause, String fieldName, String typeName) {
    super(cause, "Duplicate field '%s' in type '%s'", fieldName, typeName);
  }
}