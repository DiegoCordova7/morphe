package dev.morphe.compiler.exception.operator;

/**
 * Thrown to indicate that a required unary operator parameter was unexpectedly {@code null}.
 */
public final class NullUnaryOperatorException extends CompilerOperatorException {

  /**
   * Constructs a new null unary operator exception with a default detail message.
   */
  public NullUnaryOperatorException() {
    super("Unary operator cannot be null");
  }
}