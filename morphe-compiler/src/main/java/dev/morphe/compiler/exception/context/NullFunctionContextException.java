package dev.morphe.compiler.exception.context;

/**
 * Thrown to indicate that a required function compilation context instance was unexpectedly {@code null}.
 */
public final class NullFunctionContextException extends CompilerContextException {

  /**
   * Constructs a new null function context exception with a default detail message.
   */
  public NullFunctionContextException() {
    super("Function context cannot be null");
  }
}