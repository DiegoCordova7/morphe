package dev.morphe.bytecode.type;

import dev.morphe.bytecode.exception.argument.NullArgumentException;

/**
 * Represents an array type in the Morphe bytecode type system.
 *
 * <p>
 * An array type is defined by the type of the elements it contains.
 * The element type may itself be another {@link ArrayBytecodeType},
 * allowing nested array types to represent multidimensional arrays.
 * </p>
 *
 * <p>
 * For example, an {@code Integer[][]} type can be represented as:
 * </p>
 *
 * <pre>
 * new ArrayBytecodeType(
 *     new ArrayBytecodeType(
 *         PrimitiveBytecodeType.INTEGER
 *     )
 * )
 * </pre>
 *
 * <p>
 * This class represents bytecode-level type information and does not
 * depend on the Morphe runtime type system.
 * </p>
 */
public final class ArrayBytecodeType implements IBytecodeType {

  /**
   * The type of the elements contained in this array.
   */
  private final IBytecodeType elementType;

  /**
   * Creates an array bytecode type containing values of the specified type.
   *
   * @param elementType the type of the elements stored in the array
   * @throws NullArgumentException if {@code elementType} is {@code null}
   */
  public ArrayBytecodeType(IBytecodeType elementType) {
    if (elementType == null) throw new NullArgumentException("elementType");
    this.elementType = elementType;
  }

  /**
   * Returns the type of the values contained in the array.
   *
   * <p>
   * If the returned type is another {@link ArrayBytecodeType}, the
   * represented type is multidimensional.
   * </p>
   *
   * @return the array element type
   */
  public IBytecodeType elementType() {
    return elementType;
  }

  /**
   * Returns the general kind of this bytecode type.
   *
   * @return {@link BytecodeTypeKind#ARRAY}
   */
  @Override
  public BytecodeTypeKind kind() {
    return BytecodeTypeKind.ARRAY;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof ArrayBytecodeType other)) return false;
    return elementType.equals(other.elementType);
  }

  @Override
  public int hashCode() {
    return elementType.hashCode();
  }

  @Override
  public String toString() {
    return elementType + "[]";
  }
}