package dev.morphe.engine.exception;

/**
 * Thrown to indicate that a required engine phase instance was unexpectedly {@code null}.
 */
public final class NullEnginePhaseException extends RuntimeException {

  /**
   * Constructs a new null engine phase exception with a default detail message.
   */
  public NullEnginePhaseException() {
    super("Engine phase cannot be null");
  }
}