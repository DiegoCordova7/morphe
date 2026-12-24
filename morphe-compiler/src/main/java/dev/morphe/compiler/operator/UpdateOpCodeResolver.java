package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.UpdateOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.compiler.exception.operator.NullUpdateOperatorException;

/**
 * Resolves update operators into their corresponding arithmetic bytecode operation codes.
 */
public final class UpdateOpCodeResolver {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private UpdateOpCodeResolver() {}

  /**
   * Resolves the given update operator into an {@link ArithmeticOpCode}.
   *
   * @param operator the update operator to resolve
   * @return the corresponding arithmetic operation code
   * @throws NullUpdateOperatorException if {@code operator} is {@code null}
   */
  public static ArithmeticOpCode resolve(UpdateOperator operator) {
    if (operator == null) throw new NullUpdateOperatorException();
    return switch (operator) {
      case INCREMENT -> ArithmeticOpCode.ADD;
      case DECREMENT -> ArithmeticOpCode.SUB;
    };
  }
}