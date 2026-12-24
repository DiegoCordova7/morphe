package dev.morphe.compiler.exception.pattern;

/**
 * Thrown to indicate that a range boundary pattern type is unsupported.
 */
public final class UnsupportedRangeBoundaryException extends CompilerPatternException {

  /**
   * Constructs a new unsupported range boundary exception for the given class name.
   *
   * @param className the class name of the unsupported boundary pattern
   */
  public UnsupportedRangeBoundaryException(final String className) {
    super("Unsupported range boundary: %s", className);
  }
}