package dev.morphe.semantic.exception.pattern;

import dev.morphe.ast.type.IASTType;

/**
 * Exception thrown when an unsupported pattern type is encountered during semantic analysis.
 */
public final class UnsupportedPatternTypeException extends PatternException {

  /**
   * Creates a new unsupported pattern type exception with the specified expected type.
   *
   * @param expectedType the unsupported or unexpected pattern type
   */
  public UnsupportedPatternTypeException(IASTType expectedType) {
    super("Unsoppresent pattern type: " + expectedType);
  }
}