package dev.morphe.compiler.exception.context;

/**
 * Thrown to indicate that a required label parameter was unexpectedly {@code null}.
 */
public final class NullLabelException extends CompilerContextException {

  /**
   * Constructs a new null label exception for the specified parameter name.
   *
   * @param parameterName the name of the parameter that was null
   */
  public NullLabelException(String parameterName) {
    super("Label parameter cannot be null: %s", parameterName);
  }
}