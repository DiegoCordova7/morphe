package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.BinaryOperator;
import dev.morphe.bytecode.instructions.opcodes.*;
import dev.morphe.compiler.exception.operator.NullBinaryOperatorException;

/**
 * Resolves binary operators into their corresponding bytecode operation codes.
 */
public final class BinaryOpCodeResolver {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private BinaryOpCodeResolver() {}

  /**
   * Resolves the given binary operator into its corresponding bytecode operation code.
   *
   * @param operator the binary operator to resolve
   * @return the corresponding bytecode operation code
   * @throws NullBinaryOperatorException if {@code operator} is {@code null}
   */
  public static IOpCode resolve(BinaryOperator operator) {
    if (operator == null) throw new NullBinaryOperatorException();
    return switch (operator) {
      case ADD -> ArithmeticOpCode.ADD;
      case SUBTRACT -> ArithmeticOpCode.SUB;
      case MULTIPLY -> ArithmeticOpCode.MUL;
      case DIVIDE -> ArithmeticOpCode.DIV;
      case MODULO -> ArithmeticOpCode.MOD;
      case EQUAL -> ComparisonOpCode.EQ;
      case NOT_EQUAL -> ComparisonOpCode.NEQ;
      case STRUCT_MATCH -> CompositeOpCode.STRUCT_MATCH;
      case IS -> CompositeOpCode.TRAIT_SATISFIES;
      case GREATER -> ComparisonOpCode.GT;
      case GREATER_OR_EQUAL -> ComparisonOpCode.GTE;
      case LESS -> ComparisonOpCode.LT;
      case LESS_OR_EQUAL -> ComparisonOpCode.LTE;
      case AND -> LogicalOpCode.AND;
      case OR -> LogicalOpCode.OR;
    };
  }
}