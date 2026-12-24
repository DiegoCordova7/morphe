package dev.morphe.bytecode.constants;

/**
 * Represents a double-precision floating-point literal
 * stored in a bytecode constant pool.
 */
public final class DoubleConstant implements IConstant {

  /**
   * The double-precision floating-point literal value.
   */
  private final double value;

  /**
   * Creates a double constant.
   *
   * @param value the double value
   */
  public DoubleConstant(double value) {
    this.value = value;
  }

  /**
   * Returns the double value.
   *
   * @return the double value
   */
  public double value() {
    return value;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof DoubleConstant other)) return false;
    return Double.compare(value, other.value) == 0;
  }

  @Override
  public int hashCode() {
    return Double.hashCode(value);
  }

  @Override
  public String toString() {
    return Double.toString(value);
  }
}