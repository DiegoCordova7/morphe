package dev.morphe.compiler.exception.operator;

import dev.morphe.ast.operator.AssignmentOperator;

/**
 * Thrown to indicate that an assignment operator is not a supported arithmetic operator.
 */
public final class UnsupportedArithmeticOperatorException extends CompilerOperatorException {

  /**
   * Constructs a new unsupported arithmetic operator exception for the given operator.
   *
   * @param operator the unsupported assignment operator
   */
  public UnsupportedArithmeticOperatorException(AssignmentOperator operator) {
    super("Assignment operator is not an arithmetic operator: %s", operator);
  }
}