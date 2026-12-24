package dev.morphe.bytecode.exception.argument;

/**
 * Indicates that an argument has an invalid value for the operation being
 * performed.
 *
 * <p>This exception is used when an argument is present but does not satisfy
 * the constraints required by the receiving operation.</p>
 */
public final class InvalidArgumentException extends ArgumentException {

  /**
   * Creates an exception for an invalid argument.
   *
   * @param argumentName the name of the invalid argument
   * @param reason the reason why the argument is invalid
   */
  public InvalidArgumentException(String argumentName, String reason) {
    super("Invalid argument '%s': %s", argumentName, reason);
  }
}