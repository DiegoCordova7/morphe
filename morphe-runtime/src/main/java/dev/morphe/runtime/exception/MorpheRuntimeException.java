package dev.morphe.runtime.exception;

/**
 * Base exception for runtime errors raised by the Morphe runtime.
 *
 * <p>All Morphe runtime-specific exceptions extend this class,
 * allowing callers to catch either a specific error or any runtime
 * error originating from the runtime system.</p>
 */
public abstract class MorpheRuntimeException extends RuntimeException {

  /**
   * Creates a runtime exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected MorpheRuntimeException(String message, Object... args) {
    super(String.format(message, args));
  }

  /**
   * Creates a runtime exception with a formatted message and
   * an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected MorpheRuntimeException(Throwable cause, String message, Object... args) {
    super(String.format(message, args), cause);
  }
}