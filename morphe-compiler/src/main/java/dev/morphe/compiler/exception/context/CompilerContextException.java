package dev.morphe.compiler.exception.context;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring within compiler contexts (scopes, slots, functions, loops).
 */
public abstract class CompilerContextException extends CompilerException {

  /**
   * Creates a new compiler context exception.
   *
   * @param message the exception message format
   * @param args the arguments used to format the message
   */
  protected CompilerContextException(String message, Object... args) {
    super(message, args);
  }
}