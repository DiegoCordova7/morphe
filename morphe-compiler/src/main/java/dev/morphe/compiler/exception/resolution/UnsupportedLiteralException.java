package dev.morphe.compiler.exception.resolution;

/**
 * Thrown when an unsupported literal value is encountered during constant resolution.
 */
public final class UnsupportedLiteralException extends CompilerResolutionException {

  /**
   * Creates an unsupported literal exception for the given value.
   *
   * @param value the unsupported literal value object
   */
  public UnsupportedLiteralException(Object value) {
    super("Unsupported literal value: %s", value);
  }
}