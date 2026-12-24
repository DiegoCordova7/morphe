package dev.morphe.bytecode.instructions.opcodes;

/**
 * Comparison bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These instructions consume two values from the VM stack, compare them,
 * and push the resulting boolean value onto the stack.
 * </p>
 */
public enum ComparisonOpCode implements IOpCode {

  /**
   * Tests whether two values are equal.
   */
  EQ(0),

  /**
   * Tests whether two values are not equal.
   */
  NEQ(0),

  /**
   * Tests whether the first value is greater than the second.
   */
  GT(0),

  /**
   * Tests whether the first value is greater than or equal to the second.
   */
  GTE(0),

  /**
   * Tests whether the first value is less than the second.
   */
  LT(0),

  /**
   * Tests whether the first value is less than or equal to the second.
   */
  LTE(0);

  /**
   * The number of operands associated with this comparison bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new comparison opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  ComparisonOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}