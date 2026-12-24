package dev.morphe.compiler.exception;

/**
 * Thrown to indicate that a required compilation unit instance was unexpectedly {@code null}.
 */
public final class NullCompilationUnitException extends CompilerException {

  /**
   * Constructs a new null compilation unit exception with a default detail message.
   */
  public NullCompilationUnitException() {
    super("Compilation unit cannot be null");
  }
}