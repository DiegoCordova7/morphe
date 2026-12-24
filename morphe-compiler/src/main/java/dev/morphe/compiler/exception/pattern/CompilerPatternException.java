package dev.morphe.compiler.exception.pattern;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring during pattern compilation and matching.
 */
public abstract class CompilerPatternException extends CompilerException {

  /**
   * Creates a new compiler pattern exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerPatternException(String message, Object... args) {
    super(message, args);
  }
}