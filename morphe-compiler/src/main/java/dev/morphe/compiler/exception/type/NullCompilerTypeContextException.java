package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that a required compiler context instance was unexpectedly {@code null} during type resolution.
 */
public final class NullCompilerTypeContextException extends CompilerTypeException {

  /**
   * Constructs a new null compiler type context exception with a default detail message.
   */
  public NullCompilerTypeContextException() {
    super("Compiler context cannot be null");
  }
}