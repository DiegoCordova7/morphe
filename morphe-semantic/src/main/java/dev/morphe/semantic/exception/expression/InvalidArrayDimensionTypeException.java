package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when an array dimension or index expression evaluates to a non-integer type.
 */
public final class InvalidArrayDimensionTypeException extends SemanticException {

  /**
   * Creates a new invalid array dimension type exception with the specified actual type.
   *
   * @param actualType the actual type found for the array dimension
   */
  public InvalidArrayDimensionTypeException(IASTType actualType) {
    super("Array dimension must be of type Integer, but found: " + actualType);
  }
}