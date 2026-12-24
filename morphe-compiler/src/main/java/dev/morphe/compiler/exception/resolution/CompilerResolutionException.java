package dev.morphe.compiler.exception.resolution;

import dev.morphe.compiler.exception.CompilerException;

/**
 * Base exception for errors occurring during literal or native instruction resolution.
 */
public abstract class CompilerResolutionException extends CompilerException {

  /**
   * Creates a new compiler resolution exception with a formatted message.
   *
   * @param message the message format
   * @param args the arguments used to format the message
   */
  protected CompilerResolutionException(String message, Object... args) {
    super(message, args);
  }
}