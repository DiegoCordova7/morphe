package dev.morphe.bytecode.type;

/**
 * Represents the absence of a return value at the bytecode level.
 *
 * <p>
 * This type is used exclusively as the declared return type of
 * {@link FunctionBytecodeType function types} whose execution does not
 * produce a value.
 * </p>
 *
 * <p>
 * Unlike primitive bytecode types, this type does not describe a runtime
 * value. It exists only to complete function signatures encoded in
 * bytecode.
 * </p>
 *
 * <p>
 * Since all void bytecode types are identical and stateless, this class
 * exposes a single shared {@link #INSTANCE} rather than allowing multiple
 * instances to be created.
 * </p>
 */
public final class VoidBytecodeType implements IBytecodeType {

  /**
   * The shared instance of the void bytecode type.
   */
  public static final VoidBytecodeType INSTANCE = new VoidBytecodeType();

  /**
   * Prevents external instantiation.
   */
  private VoidBytecodeType() {}

  /**
   * Returns the general kind of this bytecode type.
   *
   * @return {@link BytecodeTypeKind#VOID}
   */
  @Override
  public BytecodeTypeKind kind() {
    return BytecodeTypeKind.VOID;
  }

  @Override
  public String toString() {
    return "VOID";
  }
}