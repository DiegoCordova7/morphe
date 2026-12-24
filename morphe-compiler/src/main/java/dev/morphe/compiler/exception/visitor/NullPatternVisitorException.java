package dev.morphe.compiler.exception.visitor;

/**
 * Thrown to indicate that a required pattern visitor instance was unexpectedly {@code null}.
 */
public final class NullPatternVisitorException extends CompilerVisitorException {

  /**
   * Constructs a new null pattern visitor exception with a default detail message.
   */
  public NullPatternVisitorException() {
    super("Pattern visitor cannot be null");
  }
}