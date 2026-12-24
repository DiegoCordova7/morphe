package dev.morphe.compiler.exception.resolution;

/**
 * Thrown to indicate that an unknown or unsupported native function name was encountered during resolution.
 */
public final class UnknownNativeFunctionException extends CompilerResolutionException {

  /**
   * Constructs a new unknown native function exception for the specified function name.
   *
   * @param functionName the unknown or unsupported native function name
   */
  public UnknownNativeFunctionException(String functionName) {
    super("Unknown native function: %s", functionName);
  }
}