package dev.morphe.bytecode.instructions.opcodes;

/**
 * Logical bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These instructions consume boolean values from the VM stack and push
 * the resulting boolean value onto the stack.
 * </p>
 */
public enum LogicalOpCode implements IOpCode {

  /**
   * Computes the logical conjunction of two boolean values.
   */
  AND(0),

  /**
   * Computes the logical disjunction of two boolean values.
   */
  OR(0),

  /**
   * Negates a boolean value.
   */
  NOT(0);

  /**
   * The number of operands associated with this logical bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new logical opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  LogicalOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}