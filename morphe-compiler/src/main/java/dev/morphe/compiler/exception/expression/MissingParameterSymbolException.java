package dev.morphe.compiler.exception.expression;

/**
 * Thrown when a parameter symbol is unexpectedly missing or null during lambda expression compilation.
 */
public final class MissingParameterSymbolException extends CompilerExpressionException {

  /**
   * Creates a missing parameter symbol exception.
   */
  public MissingParameterSymbolException() {
    super("Parameter symbol was not found");
  }
}
