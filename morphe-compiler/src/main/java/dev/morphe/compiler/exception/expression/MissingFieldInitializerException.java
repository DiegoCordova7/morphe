package dev.morphe.compiler.exception.expression;

/**
 * Thrown to indicate that a required field initializer is missing for a composite instance expression.
 */
public final class MissingFieldInitializerException extends CompilerExpressionException {

  /**
   * Constructs a new missing field initializer exception for the specified field name.
   *
   * @param fieldName the name of the missing composite field
   */
  public MissingFieldInitializerException(final String fieldName) {
    super("Missing initializer for composite field: %s", fieldName);
  }
}