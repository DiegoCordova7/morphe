package dev.morphe.compiler.exception.visitor;

/**
 * Thrown to indicate that a required statement visitor instance was unexpectedly {@code null}.
 */
public final class NullStatementVisitorException extends CompilerVisitorException {

  /**
   * Constructs a new null statement visitor exception with a default detail message.
   */
  public NullStatementVisitorException() {
    super("Statement visitor cannot be null");
  }
}