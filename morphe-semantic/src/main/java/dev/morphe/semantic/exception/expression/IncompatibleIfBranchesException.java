package dev.morphe.semantic.exception.expression;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when the 'then' and 'else' branches of an if expression or statement have incompatible types.
 */
public final class IncompatibleIfBranchesException extends SemanticException {

  /**
   * Creates a new incompatible if branches exception with the specified branch types.
   *
   * @param thenType the type of the then branch
   * @param elseType the type of the else branch
   */
  public IncompatibleIfBranchesException(IASTType thenType, IASTType elseType) {
    super("If branches have incompatible types: '" + thenType + "' and '" + elseType + "'");
  }
}