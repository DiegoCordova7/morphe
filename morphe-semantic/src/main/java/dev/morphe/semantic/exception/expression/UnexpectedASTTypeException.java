package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Thrown when an unexpected AST type is encountered where a composite-like
 * structure was required.
 */
public final class UnexpectedASTTypeException extends SemanticException {

  /**
   * Creates an unexpected AST type exception.
   *
   * @param type the unexpected AST type instance encountered
   */
  public UnexpectedASTTypeException(IASTType type) {
    super(String.format("Expected composite-like type, got: %s", type.getClass().getSimpleName()));
  }
}