package dev.morphe.compiler.exception.expression;

/**
 * Thrown to indicate that a composite instance expression did not resolve to a composite bytecode type.
 */
public final class NonCompositeTypeException extends CompilerExpressionException {

  /**
   * Constructs a new non-composite type exception with a default detail message.
   */
  public NonCompositeTypeException() {
    super("Composite instance expression did not resolve to a composite bytecode type");
  }
}