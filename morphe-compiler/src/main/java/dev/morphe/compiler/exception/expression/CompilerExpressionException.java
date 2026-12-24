package dev.morphe.compiler.exception.expression;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring during expression compilation.
 */
public abstract class CompilerExpressionException extends CompilerException {

  /**
   * Creates a new compiler expression exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerExpressionException(String message, Object... args) {
    super(message, args);
  }
}