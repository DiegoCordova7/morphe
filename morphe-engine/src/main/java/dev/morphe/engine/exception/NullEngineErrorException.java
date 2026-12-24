package dev.morphe.engine.exception;

/**
 * Thrown to indicate that a required error instance was unexpectedly {@code null}.
 */
public final class NullEngineErrorException extends RuntimeException {

  /**
   * Constructs a new null error exception with a default detail message.
   */
  public NullEngineErrorException() {
    super("Error cannot be null");
  }
}