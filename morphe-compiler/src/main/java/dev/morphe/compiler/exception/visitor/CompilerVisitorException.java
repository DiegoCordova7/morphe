package dev.morphe.compiler.exception.visitor;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring within compiler visitors.
 */
public abstract class CompilerVisitorException extends CompilerException {

  /**
   * Creates a new compiler visitor exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerVisitorException(String message, Object... args) {
    super(message, args);
  }
}