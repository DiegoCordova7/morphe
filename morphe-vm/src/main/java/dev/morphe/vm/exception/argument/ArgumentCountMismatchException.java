package dev.morphe.vm.exception.argument;

/**
 * Thrown when the number of supplied arguments during a function call
 * does not match the function's expected parameter count.
 */
public final class ArgumentCountMismatchException extends ArgumentException {

  /**
   * Creates an exception indicating an argument count mismatch.
   *
   * @param expected the expected number of arguments
   * @param actual the actual number of arguments received
   */
  public ArgumentCountMismatchException(int expected, int actual) {
    super("Expected %d arguments but received %d", expected, actual);
  }
}