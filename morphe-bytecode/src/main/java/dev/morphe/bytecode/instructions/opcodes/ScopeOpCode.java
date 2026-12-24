package dev.morphe.bytecode.instructions.opcodes;

/**
 * Scope-related bytecode operations supported by the Morphe VM.
 *
 * <p>
 * These instructions provide variable access and runtime scope management.
 * Variable access instructions use an immediate operand identifying the
 * variable slot within the active scope.
 * </p>
 */
public enum ScopeOpCode implements IOpCode {

  /**
  * Declares a variable slot in the current runtime scope.
  *
  * <p>The operand identifies the variable slot that is introduced into the
  * active scope. The declaration itself does not initialize the variable;
  * initialization and assignment are handled separately by the appropriate
  * stack and scope operations.</p>
  */
  DECLARE(1),

  /**
   * Removes the value at the top of the stack and stores it in the variable
   * slot identified by the operand.
   */
  STORE(1),

  /**
   * Loads the value from the variable slot identified by the operand and
   * pushes it onto the stack.
   */
  LOAD(1),

  /**
   * Loads the value from the captured variable slot identified by the operand
   * and pushes it onto the stack.
   */
  LOAD_CAPTURE(1),

  /**
   * Removes the value at the top of the stack and stores it in the captured
   * variable slot identified by the operand.
   */
  STORE_CAPTURE(1),

  /**
   * Creates and enters a new nested runtime scope.
   */
  ENTER_SCOPE(0),

  /**
   * Exits the current runtime scope and restores its parent.
   */
  EXIT_SCOPE(0);

  /**
   * The number of operands associated with this scope bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new scope opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  ScopeOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}