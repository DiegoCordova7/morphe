package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.UnaryOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.bytecode.instructions.opcodes.LogicalOpCode;
import dev.morphe.compiler.exception.operator.NullUnaryOperatorException;

/**
 * Resolves unary operators into their corresponding bytecode operation codes.
 */
public final class UnaryOpCodeResolver {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private UnaryOpCodeResolver() {}

  /**
   * Resolves the given unary operator into its corresponding bytecode operation code.
   *
   * @param operator the unary operator to resolve
   * @return the corresponding bytecode operation code
   * @throws NullUnaryOperatorException if {@code operator} is {@code null}
   */
  public static IOpCode resolve(UnaryOperator operator) {
    if (operator == null) throw new NullUnaryOperatorException();
    return switch (operator) {
      case MINUS -> ArithmeticOpCode.NEG;
      case NOT -> LogicalOpCode.NOT;
    };
  }
}