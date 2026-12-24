package dev.morphe.bytecode.exception;

/**
 * Base exception for errors originating from the Morphe bytecode layer.
 *
 * <p>
 * All bytecode-specific exceptions extend this class, allowing callers
 * to handle bytecode failures through a common exception type while
 * preserving more specific exception categories when needed.
 * </p>
 *
 * <p>
 * Exception messages are formatted using {@link String#format(String,
 * Object...)}.
 * </p>
 */
public abstract class BytecodeException extends RuntimeException {

  /**
   * Creates a bytecode exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected BytecodeException(String message, Object... args) {
    super(String.format(message, args));
  }

  /**
   * Creates a bytecode exception with a formatted message and underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected BytecodeException(Throwable cause, String message, Object... args) {
    super(String.format(message, args), cause);
  }
}