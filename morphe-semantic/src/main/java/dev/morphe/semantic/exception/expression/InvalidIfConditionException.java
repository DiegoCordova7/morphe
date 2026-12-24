package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when an if statement condition evaluates to a non-boolean type.
 */
public final class InvalidIfConditionException extends SemanticException {

  /**
   * Creates a new invalid if condition exception with the specified found type.
   *
   * @param type the actual invalid type found for the if condition
   */
  public InvalidIfConditionException(IASTType type) {
    super("If condition must be boolean, but found '" + type + "'");
  }
}