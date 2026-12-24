package dev.morphe.engine.exception;

/**
 * Thrown to indicate that the provided source code string is unexpectedly {@code null}.
 */
public final class NullCodeException extends RuntimeException {

  /**
   * Constructs a new null code exception with a default detail message.
   */
  public NullCodeException() {
    super("Code cannot be null");
  }
}