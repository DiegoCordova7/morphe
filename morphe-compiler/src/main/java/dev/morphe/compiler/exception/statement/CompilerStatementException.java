package dev.morphe.compiler.exception.statement;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring within compiler statements.
 */
public abstract class CompilerStatementException extends CompilerException {

  /**
   * Creates a new compiler statement exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerStatementException(String message, Object... args) {
    super(message, args);
  }
}