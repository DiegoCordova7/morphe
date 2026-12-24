package dev.morphe.compiler.exception.operator;

/**
 * Thrown to indicate that a required binary operator parameter was unexpectedly {@code null}.
 */
public final class NullBinaryOperatorException extends CompilerOperatorException {

  /**
   * Constructs a new null binary operator exception with a default detail message.
   */
  public NullBinaryOperatorException() {
    super("Binary operator cannot be null");
  }
}