package dev.morphe.compiler.exception.operator;

/**
 * Thrown to indicate that a required assignment operator parameter was unexpectedly {@code null}.
 */
public final class NullAssignmentOperatorException extends CompilerOperatorException {

  /**
   * Constructs a new null assignment operator exception with a default detail message.
   */
  public NullAssignmentOperatorException() {
    super("Assignment operator cannot be null");
  }
}