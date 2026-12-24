package dev.morphe.bytecode.instructions.opcodes;

/**
 * Control-flow bytecode operations supported by the Morphe VM.
 *
 * <p>
 * Jump instructions use an immediate operand containing the target
 * instruction index. Conditional jumps consume the condition from the
 * VM stack.
 * </p>
 */
public enum ControlOpCode implements IOpCode {

  /**
   * Terminates program execution.
   */
  HALT(0),

  /**
   * Transfers execution unconditionally to the instruction whose index
   * is specified by the operand.
   */
  JMP(1),

  /**
   * Transfers execution to the instruction whose index is specified by
   * the operand when the condition at the top of the stack is false.
   */
  JMP_IF_FALSE(1),

  /**
   * Transfers execution to the instruction whose index is specified by
   * the operand when the condition at the top of the stack is true.
   */
  JMP_IF_TRUE(1);

  /**
   * The number of operands associated with this control bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new control opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  ControlOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}