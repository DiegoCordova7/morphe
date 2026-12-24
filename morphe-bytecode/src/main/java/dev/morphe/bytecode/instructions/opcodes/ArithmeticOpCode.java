package dev.morphe.bytecode.instructions.opcodes;

/**
 * Arithmetic bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These opcodes consume numeric values from the VM stack and produce
 * a numeric result according to the operation performed.
 * </p>
 */
public enum ArithmeticOpCode implements IOpCode {
  /**
   * Adds the two topmost numeric values on the VM stack.
   */
  ADD(0),

  /**
   * Subtracts the topmost numeric value from the preceding value on the VM
   * stack.
   */
  SUB(0),

  /**
   * Multiplies the two topmost numeric values on the VM stack.
   */
  MUL(0),

  /**
   * Divides the preceding numeric value on the VM stack by the topmost
   * numeric value.
   */
  DIV(0),

  /**
   * Computes the remainder of the preceding numeric value on the VM stack
   * divided by the topmost numeric value.
   */
  MOD(0),

  /**
   * Negates the topmost numeric value on the VM stack.
   */
  NEG(0);

  /**
   * The number of operands associated with this array bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new arithmetic opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  ArithmeticOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}