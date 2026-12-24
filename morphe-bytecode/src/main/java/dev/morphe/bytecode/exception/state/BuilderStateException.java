package dev.morphe.bytecode.exception.state;

import dev.morphe.bytecode.exception.BytecodeException;

/**
 * Base exception for errors involving invalid state or sequence of operations
 * during bytecode construction.
 */
public abstract class BuilderStateException extends BytecodeException {

  /**
   * Creates a builder state exception.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected BuilderStateException(String message, Object... args) {
    super(message, args);
  }

  /**
   * Creates a builder state exception with an underlying cause.
   *
   * @param cause the underlying cause
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected BuilderStateException(Throwable cause, String message, Object... args) {
    super(cause, message, args);
  }
}