package dev.morphe.bytecode.constants;

/**
 * Represents an integer literal stored in a bytecode constant pool.
 */
public final class IntegerConstant implements IConstant {

  /**
   * The integer literal value.
   */
  private final int value;

  /**
   * Creates an integer constant.
   *
   * @param value the integer value
   */
  public IntegerConstant(int value) {
    this.value = value;
  }

  /**
   * Returns the integer value.
   *
   * @return the integer value
   */
  public int value() {
    return value;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof IntegerConstant other)) return false;
    return value == other.value;
  }

  @Override
  public int hashCode() {
    return Integer.hashCode(value);
  }

  @Override
  public String toString() {
    return Integer.toString(value);
  }
}