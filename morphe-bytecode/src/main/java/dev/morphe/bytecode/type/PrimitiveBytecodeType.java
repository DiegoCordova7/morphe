package dev.morphe.bytecode.type;

/**
 * Represents the primitive types supported by the Morphe bytecode layer.
 *
 * <p>
 * Primitive bytecode types describe the basic value types supported
 * directly by bytecode. They are independent from the corresponding
 * runtime value implementations.
 * </p>
 */
public enum PrimitiveBytecodeType implements IBytecodeType {

  /**
   * Represents an integer type.
   */
  INTEGER(BytecodeTypeKind.INTEGER),

  /**
   * Represents a double-precision floating-point type.
   */
  DOUBLE(BytecodeTypeKind.DOUBLE),

  /**
   * Represents a boolean type.
   */
  BOOLEAN(BytecodeTypeKind.BOOLEAN),

  /**
   * Represents a string type.
   */
  STRING(BytecodeTypeKind.STRING);

  /**
   * The general kind associated with this primitive bytecode type.
   */
  private final BytecodeTypeKind kind;

  /**
   * Constructs a new primitive bytecode type with the specified kind.
   *
   * @param kind the corresponding bytecode type kind
   */
  PrimitiveBytecodeType(BytecodeTypeKind kind) {
    this.kind = kind;
  }

  /**
   * Returns the general kind of this primitive bytecode type.
   *
   * @return the corresponding primitive bytecode type kind
   */
  @Override
  public BytecodeTypeKind kind() {
    return kind;
  }
}