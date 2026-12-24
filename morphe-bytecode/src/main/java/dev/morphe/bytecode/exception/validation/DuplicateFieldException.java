package dev.morphe.bytecode.exception.validation;

/**
 * Thrown when a bytecode composite type declares multiple fields
 * with the same name.
 */
public final class DuplicateFieldException extends ValidationException {

  /**
   * Creates a duplicate field exception.
   *
   * @param fieldName the duplicated field name
   */
  public DuplicateFieldException(String fieldName) {
    super("Duplicate field '%s'.", fieldName);
  }
}