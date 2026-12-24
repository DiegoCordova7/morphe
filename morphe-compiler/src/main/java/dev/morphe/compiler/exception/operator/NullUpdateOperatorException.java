package dev.morphe.compiler.exception.operator;

/**
 * Thrown to indicate that a required update operator parameter was unexpectedly {@code null}.
 */
public final class NullUpdateOperatorException extends CompilerOperatorException {

  /**
   * Constructs a new null update operator exception with a default detail message.
   */
  public NullUpdateOperatorException() {
    super("Update operator cannot be null");
  }
}