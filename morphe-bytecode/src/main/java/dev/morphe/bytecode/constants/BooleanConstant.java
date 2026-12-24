package dev.morphe.bytecode.constants;

/**
 * Represents a boolean literal stored in a bytecode constant pool.
 */
public final class BooleanConstant implements IConstant {

  /**
   * The boolean literal value.
   */
  private final boolean value;

  /**
   * Creates a boolean constant.
   *
   * @param value the boolean value
   */
  public BooleanConstant(boolean value) {
    this.value = value;
  }

  /**
   * Returns the boolean value.
   *
   * @return the boolean value
   */
  public boolean value() {
    return value;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof BooleanConstant other)) return false;
    return value == other.value;
  }

  @Override
  public int hashCode() {
    return Boolean.hashCode(value);
  }

  @Override
  public String toString() {
    return Boolean.toString(value);
  }
}