package dev.morphe.bytecode.exception.argument;

/**
 * Thrown when a required bytecode argument is {@code null}.
 */
public final class NullArgumentException extends ArgumentException {

  /**
   * Creates a null argument exception.
   *
   * @param argumentName the name of the argument that was {@code null}
   */
  public NullArgumentException(String argumentName) {
    super("Argument cannot be null: %s", argumentName);
  }
}