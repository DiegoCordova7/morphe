package dev.morphe.engine.exception;

/**
 * Thrown to indicate that the provided output handler instance is unexpectedly {@code null}.
 */
public final class NullOutputHandlerException extends RuntimeException {

  /**
   * Constructs a new null output handler exception with a default detail message.
   */
  public NullOutputHandlerException() {
    super("Output handler cannot be null");
  }
}