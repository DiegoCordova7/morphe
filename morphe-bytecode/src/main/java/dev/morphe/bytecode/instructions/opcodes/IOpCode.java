package dev.morphe.bytecode.instructions.opcodes;

/**
 * Marker interface for all bytecode opcodes.
 *
 * <p>
 * Opcodes define the operations that can be represented in Morphe bytecode.
 * Implementations are typically provided as enums grouped by category
 * (arithmetic, control flow, stack operations, and so on).
 * </p>
 */
public sealed interface IOpCode
    permits ArithmeticOpCode, ArrayOpCode, CallOpCode, ComparisonOpCode, CompositeOpCode, ControlOpCode, IOOpCode, LogicalOpCode, ScopeOpCode, StackOpCode {
  /**
   * Returns the number of immediate operands required by this opcode.
   *
   * @return the required operand count
   */
  int operandCount();
}