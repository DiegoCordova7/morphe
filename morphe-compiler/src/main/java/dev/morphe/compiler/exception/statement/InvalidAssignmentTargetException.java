package dev.morphe.compiler.exception.statement;

/**
 * Thrown to indicate that an assignment target expression is invalid.
 */
public final class InvalidAssignmentTargetException extends CompilerStatementException {

  /**
   * Constructs a new invalid assignment target exception for the specified class name.
   *
   * @param className the class name of the invalid assignment target
   */
  public InvalidAssignmentTargetException(final String className) {
    super("Invalid assignment target: %s", className);
  }
}