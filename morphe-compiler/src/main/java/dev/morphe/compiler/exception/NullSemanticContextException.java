package dev.morphe.compiler.exception;

/**
 * Thrown to indicate that a required semantic context instance was unexpectedly {@code null}.
 */
public final class NullSemanticContextException extends CompilerException {

  /**
   * Constructs a new null semantic context exception with a default detail message.
   */
  public NullSemanticContextException() {
    super("Semantic context cannot be null");
  }
}