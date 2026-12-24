package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when an attempt is made to invoke a value or expression whose type is not callable as a function.
 */
public final class InvalidFunctionCallException extends SemanticException {

  /**
   * Creates a new invalid function call exception with the specified uncallable expression type.
   *
   * @param type the actual type of the value that was attempted to be called
   */
  public InvalidFunctionCallException(IASTType type) {
    super("Cannot call value of type '" + type + "' as a function");
  }
}