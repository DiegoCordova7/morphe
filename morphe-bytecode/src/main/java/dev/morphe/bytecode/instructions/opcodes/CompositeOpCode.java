package dev.morphe.bytecode.instructions.opcodes;

/**
 * Represents bytecode instructions for accessing and modifying fields
 * of composite values.
 */
public enum CompositeOpCode implements IOpCode {

  /**
   * Creates a composite value.
   *
   * <p>Operand 0 is the index of the composite bytecode type in the
   * program type table. The field values are consumed from the stack
   * according to the field order defined by the composite type.</p>
   */
  COMPOSITE_NEW(1),

  /**
   * Retrieves a field from a composite value.
   *
   * <p>Expects the composite value on top of the stack and pushes
   * the value stored in the specified field.</p>
   *
   * <p>Operand:</p>
   * <ul>
   *   <li>constant pool index containing the field name</li>
   * </ul>
   */
  GET_FIELD(1),

  /**
   * Assigns a value to a field of a composite value.
   *
   * <p>Expects the value and composite target on the stack and
   * stores the value in the specified field.</p>
   *
   * <p>Operand:</p>
   * <ul>
   *   <li>constant pool index containing the field name</li>
   * </ul>
   */
  SET_FIELD(1),

  /**
   * Checks structural match between two composite values (~= operator).
   *
   * <p>Expects two composite values on the stack: the target (left)
   * and the model (right). Pops both and pushes true if the target
   * contains all fields and matching values of the model.</p>
   */
  STRUCT_MATCH(0),

  /**
   * Checks if a composite value satisfies a specified trait type.
   *
   * <p>Expects a composite value (or reference) on the stack, pops it,
   * and pushes true if the composite satisfies the trait defined by the
   * constant pool index or type table index.
   * </p>
   *
   * <p>Operand:</p>
   * <ul>
   *   <li>index of the trait type in the program type table or constant pool</li>
   * </ul>
   */
  TRAIT_SATISFIES(1);

  /**
   * The number of operands associated with this composite bytecode operation.
   */
  private final int operandCount;

  /**
   * Constructs a new composite opcode with the specified operand count.
   *
   * @param operandCount the number of operands required by the opcode
   */
  CompositeOpCode(int operandCount) {
    this.operandCount = operandCount;
  }

  @Override
  public int operandCount() {
    return operandCount;
  }
}