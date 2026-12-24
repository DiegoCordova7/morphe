package dev.morphe.semantic.exception.pattern;

import dev.morphe.ast.pattern.VariablePattern;

/**
 * Exception thrown when a pattern variable references a symbol that is not a variable.
 */
public final class InvalidPatternVariableException extends PatternException {

  /**
   * Creates a new invalid pattern variable exception for the specified variable pattern.
   *
   * @param variablePattern the variable pattern that does not reference a variable
   */
  public InvalidPatternVariableException(VariablePattern variablePattern) {
    super("Pattern variable does not reference a variable: " + variablePattern.name());
  }
}