package dev.morphe.api.exception;

/**
 * Thrown when the execution of a Morphe program exceeds a safety limit
 * (such as maximum output lines, available inputs, or resource constraints).
 */
public final class MorpheExecutionLimitException extends RuntimeException {

  /**
   * Creates a new Morphe execution limit exception with the specified detail message.
   *
   * @param message the detail message explaining the limit violation
   */
  public MorpheExecutionLimitException(String message) {
    super(message);
  }
}