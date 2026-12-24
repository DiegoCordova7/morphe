package dev.morphe.runtime.value.primitive.numeric;

import dev.morphe.runtime.value.primitive.IPrimitiveValue;

/**
 * Represents a numeric primitive runtime value.
 *
 * <p>Numeric values expose a common double representation that can be
 * used by arithmetic operations regardless of their concrete type.</p>
 */
public interface INumericValue extends IPrimitiveValue {

  /**
   * Returns this numeric value as a double.
   *
   * @return the numeric value converted to double
   */
  double doubleValue();

  /**
   * Returns whether this value uses an integer representation.
   *
   * @return {@code true} if this value uses an integer representation;
   *         {@code false} otherwise
   */
  boolean isInteger();

  @Override
  boolean equals(Object obj);

  @Override
  int hashCode();

}