package dev.morphe.semantic.exception.type;

/**
 * Exception thrown when an unexpected AST type is encountered during semantic analysis or type checking.
 */
public final class UnexpectedTypeException extends TypeResolutionException {

  /**
   * Creates a new unexpected type exception with the specified detail message.
   *
   * @param message the detail message describing the unexpected type
   */
  public UnexpectedTypeException(String message) {
    super(message);
  }
}