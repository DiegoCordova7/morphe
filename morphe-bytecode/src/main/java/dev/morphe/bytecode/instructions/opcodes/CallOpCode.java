package dev.morphe.bytecode.instructions.opcodes;

/**
 * Defines the bytecode instructions responsible for function invocation
 * and returning from a function.
 *
 * <p>
 * These instructions control the creation and destruction of call frames
 * during execution. Their concrete semantics are implemented by the virtual
 * machine.
 * </p>
 */
public enum CallOpCode implements IOpCode {

  /**
   * Invokes a function identified by the function table index.
   */
  CALL(2),

  /**
   * Returns from the current function.
   */
  CALL_VALUE(0),

  /**
   * Creates a closure for the function identified by the operand.
   */
  CREATE_CLOSURE(1),

  /**
   * Returns from the current function.
   */
  RETURN(0);

  /**
   * The number of operands associated with this call bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new call opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  CallOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}