package dev.morphe.semantic.exception.pattern;

import dev.morphe.ast.pattern.VariablePattern;

/**
 * Exception thrown when a pattern variable has a type incompatible with the expected pattern type.
 */
public final class IncompatiblePatternVariableTypeException extends PatternException {

  /**
   * Creates a new incompatible pattern variable type exception for the specified variable pattern.
   *
   * @param variablePattern the variable pattern with an incompatible type
   */
  public IncompatiblePatternVariableTypeException(VariablePattern variablePattern) {
    super("Pattern variable has incompatible type: " + variablePattern.name());
  }
}