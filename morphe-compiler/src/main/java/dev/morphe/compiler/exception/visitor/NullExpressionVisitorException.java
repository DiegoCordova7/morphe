package dev.morphe.compiler.exception.visitor;

/**
 * Thrown to indicate that a required expression visitor instance was unexpectedly {@code null}.
 */
public final class NullExpressionVisitorException extends CompilerVisitorException {

  /**
   * Constructs a new null expression visitor exception with a default detail message.
   */
  public NullExpressionVisitorException() {
    super("Expression visitor cannot be null");
  }
}