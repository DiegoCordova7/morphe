package dev.morphe.compiler.exception.context;

/**
 * Thrown to indicate that a required compiler context instance was unexpectedly {@code null}.
 */
public final class NullCompilerContextException extends CompilerContextException {

  /**
   * Constructs a new null compiler context exception with a default detail message.
   */
  public NullCompilerContextException() {
    super("Compiler context cannot be null");
  }
}