package dev.morphe.bytecode.constants;

import dev.morphe.bytecode.exception.argument.NullArgumentException;

/**
 * Represents a string literal stored in a bytecode constant pool.
 */
public final class StringConstant implements IConstant {

  /**
   * The string literal value.
   */
  private final String value;

  /**
   * Creates a string constant.
   *
   * @param value the string value
   * @throws NullArgumentException if {@code value} is {@code null}
   */
  public StringConstant(String value) {
    if (value == null) throw new NullArgumentException("value");
    this.value = value;
  }

  /**
   * Returns the string value.
   *
   * @return the string value
   */
  public String value() {
    return value;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof StringConstant other)) return false;
    return value.equals(other.value);
  }

  @Override
  public int hashCode() {
    return value.hashCode();
  }

  @Override
  public String toString() {
    return value;
  }
}