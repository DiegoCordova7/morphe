package dev.morphe.compiler.exception.pattern;

/**
 * Thrown to indicate that a required AST pattern instance was unexpectedly {@code null}.
 */
public final class NullPatternException extends CompilerPatternException {

  /**
   * Constructs a new null pattern exception with a default detail message.
   */
  public NullPatternException() {
    super("Pattern cannot be null");
  }
}