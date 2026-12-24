package dev.morphe.compiler.exception.expression;

/**
 * Thrown to indicate that an update expression target is not a valid variable expression.
 */
public final class InvalidUpdateTargetException extends CompilerExpressionException {

  /**
   * Constructs a new invalid update target exception for the given class name.
   *
   * @param className the class name of the invalid update target
   */
  public InvalidUpdateTargetException(final String className) {
    super("Invalid update target: %s", className);
  }
}