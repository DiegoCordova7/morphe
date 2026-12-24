package dev.morphe.compiler.exception;

/**
 * Base exception for errors raised by the Morphe compiler.
 */
public abstract class CompilerException extends RuntimeException {

  /**
   * Creates a compiler exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerException(String message, Object... args) {
    super(String.format(message, args));
  }

  /**
   * Creates a compiler exception with a formatted message and an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerException(Throwable cause, String message, Object... args) {
    super(String.format(message, args), cause);
  }
}