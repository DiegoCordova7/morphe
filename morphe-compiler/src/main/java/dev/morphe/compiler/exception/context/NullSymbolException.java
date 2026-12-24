package dev.morphe.compiler.exception.context;

/**
 * Thrown when a required symbol parameter is unexpectedly null.
 */
public final class NullSymbolException extends CompilerContextException {

  /**
   * Constructs a new null symbol exception for the specified parameter.
   *
   * @param parameterName the name of the parameter that was null
   */
  public NullSymbolException(String parameterName) {
    super("Symbol parameter cannot be null: %s", parameterName);
  }
}