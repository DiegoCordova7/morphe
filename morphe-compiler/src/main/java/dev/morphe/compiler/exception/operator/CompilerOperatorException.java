package dev.morphe.compiler.exception.operator;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring during operator resolution and validation.
 */
public abstract class CompilerOperatorException extends CompilerException {

  /**
   * Creates a new compiler operator exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerOperatorException(String message, Object... args) {
    super(message, args);
  }
}