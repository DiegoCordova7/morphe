package dev.morphe.runtime.exception.argument;

/**
 * Thrown when an invalid function identifier is provided.
 *
 * <p>
 * Function identifiers must be non-negative values. This exception is thrown
 * when a negative identifier is used to create or otherwise identify a
 * function runtime value.
 * </p>
 */

public final class InvalidFunctionIdException extends ArgumentException {

  /**
   * Creates an exception for the specified invalid function identifier.
   *
   * @param functionId the invalid function identifier
   */
  public InvalidFunctionIdException(int functionId) {
    super("Invalid function ID: %s", functionId);
  }
}