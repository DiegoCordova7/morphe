package dev.morphe.compiler.exception.pattern;

/**
 * Thrown to indicate that a required compiler pattern context was unexpectedly {@code null}.
 */
public final class NullPatternContextException extends CompilerPatternException {

  /**
   * Constructs a new null pattern context exception with a default detail message.
   */
  public NullPatternContextException() {
    super("Context cannot be null");
  }
}