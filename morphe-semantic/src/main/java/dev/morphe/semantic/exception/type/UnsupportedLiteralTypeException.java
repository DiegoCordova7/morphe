package dev.morphe.semantic.exception.type;

/**
 * Exception thrown when a literal value cannot be mapped to a supported Morphe AST type.
 */
public final class UnsupportedLiteralTypeException extends TypeResolutionException {

  /**
   * Creates a new unsupported literal type exception for the specified literal value.
   *
   * @param value the unsupported literal value object
   */
  public UnsupportedLiteralTypeException(Object value) {
    super("Unsupported literal type: " + value.getClass().getName());
  }
}