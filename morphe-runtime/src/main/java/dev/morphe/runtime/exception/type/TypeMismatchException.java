package dev.morphe.runtime.exception.type;

import dev.morphe.runtime.type.IType;

/**
 * Thrown when a runtime value does not match the expected type.
 */
public final class TypeMismatchException extends TypeException {

  /**
   * Creates an exception for a value that does not match
   * the expected runtime type.
   *
   * @param expectedType the type expected by the operation
   * @param actualType the runtime type of the received value
   */
  public TypeMismatchException(IType expectedType, String actualType) {
    super("Invalid value: expected %s but received %s", expectedType.name(), actualType);
  }

  /**
   * Creates an exception for a value that does not match
   * the expected runtime type with an underlying cause.
   *
   * @param cause the underlying cause
   * @param expectedType the type expected by the operation
   * @param actualType the runtime type of the received value
   */
  public TypeMismatchException(Throwable cause, IType expectedType, String actualType) {
    super(cause, "Invalid value: expected %s but received %s", expectedType.name(), actualType);
  }
}