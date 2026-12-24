package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that a required AST type parameter was unexpectedly {@code null}.
 */
public final class NullASTTypeException extends CompilerTypeException {

  /**
   * Constructs a new null AST type exception with a default detail message.
   */
  public NullASTTypeException() {
    super("AST type cannot be null");
  }
}