package dev.morphe.runtime.exception.argument;

/**
 * Exception thrown when an index used to access a closure environment
 * is outside the bounds of the environment.
 */
public final class InvalidClosureEnvironmentIndexException extends ArgumentException {

  /**
   * Creates an exception for an invalid closure environment index.
   *
   * @param index the invalid index
   */
  public InvalidClosureEnvironmentIndexException(int index) {
    super("Closure environment index out of bounds: " + index);
  }
}