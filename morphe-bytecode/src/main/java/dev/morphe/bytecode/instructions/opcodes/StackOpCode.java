package dev.morphe.bytecode.instructions.opcodes;

/**
 * Stack-related bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These instructions manipulate values on the VM operand stack. Some
 * operations use immediate operands to reference entries in the constant
 * pool or memory locations.
 * </p>
 */
public enum StackOpCode implements IOpCode {

  /**
   * Pushes onto the stack the constant identified by the operand.
   */
  PUSH(1),

  /**
   * Removes the value at the top of the stack.
   */
  POP(0),

  /**
   * Copies the second value from the top of the stack onto the top.
   */
  OVER(0),

  /**
   * Duplicates the value at the top of the stack.
   */
  DUP(0),

  /**
   * Duplicates the top two values of the stack.
   */
  DUP2(0),

  /**
   * Swaps the two values at the top of the stack.
   */
  SWAP(0),

  /**
   * Rotates the top three values of the stack.
   */
  ROT(0);

  /**
   * The number of operands associated with this stack bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new stack opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  StackOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}