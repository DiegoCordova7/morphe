package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.AssignmentOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.compiler.exception.operator.NullAssignmentOperatorException;
import dev.morphe.compiler.exception.operator.UnsupportedArithmeticOperatorException;

/**
 * Resolves assignment operators into their corresponding arithmetic bytecode operation codes.
 */
public final class ArithmeticOpCodeResolver {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private ArithmeticOpCodeResolver() {}

  /**
   * Resolves the given assignment operator into an {@link ArithmeticOpCode}.
   *
   * @param operator the assignment operator to resolve
   * @return the corresponding arithmetic operation code
   * @throws NullAssignmentOperatorException if {@code operator} is {@code null}
   * @throws UnsupportedArithmeticOperatorException if {@code operator} is not an arithmetic operator
   */
  public static ArithmeticOpCode resolve(AssignmentOperator operator) {
    if (operator == null) throw new NullAssignmentOperatorException();
    return switch (operator) {
      case ADD -> ArithmeticOpCode.ADD;
      case SUBTRACT -> ArithmeticOpCode.SUB;
      case MULTIPLY -> ArithmeticOpCode.MUL;
      case DIVIDE -> ArithmeticOpCode.DIV;
      case MODULO -> ArithmeticOpCode.MOD;
      case ASSIGN -> throw new UnsupportedArithmeticOperatorException(operator);
    };
  }
}