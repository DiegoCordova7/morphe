package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when a function call argument is incompatible with the expected parameter type at a given index.
 */
public final class IncompatibleArgumentException extends SemanticException {

  /**
   * Creates a new incompatible argument exception with the specified argument index, expected type, and actual type.
   *
   * @param index the zero-based index of the incompatible argument
   * @param expected the expected parameter type
   * @param actual the actual argument type provided
   */
  public IncompatibleArgumentException(int index, IASTType expected, IASTType actual) {
    super("Argument at index " + index + " is incompatible: expected '" + expected + "' but found '" + actual + "'");
  }
}