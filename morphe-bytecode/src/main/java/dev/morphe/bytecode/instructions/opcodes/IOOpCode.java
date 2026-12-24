package dev.morphe.bytecode.instructions.opcodes;

/**
 * Input/output bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These instructions interact with the input and output services configured
 * for the VM. Values written by output operations and produced by input
 * operations are transferred through the VM stack.
 * </p>
 */
public enum IOOpCode implements IOpCode {

  /**
   * Removes the value at the top of the stack and writes it to the
   * configured output.
   */
  PRINT(0),

  /**
   * Requests a string from the configured input and pushes the resulting
   * string value onto the stack.
   */
  INPUT_STRING(0),

  /**
   * Requests an integer from the configured input and pushes the resulting
   * integer value onto the stack.
   */
  INPUT_INTEGER(0),

  /**
   * Requests a double from the configured input and pushes the resulting
   * double value onto the stack.
   */
  INPUT_DOUBLE(0),

  /**
   * Requests a boolean from the configured input and pushes the resulting
   * boolean value onto the stack.
   */
  INPUT_BOOLEAN(0);

  /**
   * The number of operands associated with this IO bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new IO opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  IOOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}