package dev.morphe.runtime.environment;

import dev.morphe.runtime.exception.argument.NullArgumentException;
import dev.morphe.runtime.value.IValue;

/**
 * Represents a mutable storage cell for a runtime variable.
 *
 * <p>
 * Variable cells allow local variables and closures to share access to the
 * same value. Updating the value stored in a cell is therefore visible to
 * every closure or scope that references that cell.
 * </p>
 */
public final class VariableCell {

  /**
   * The runtime value currently stored in this cell.
   */
  private IValue value;

  /**
   * Creates a variable cell containing the given value.
   *
   * @param value the initial value
   *
   * @throws NullArgumentException if {@code value} is null
   */
  public VariableCell(IValue value) {
    if (value == null) throw new NullArgumentException("value");
    this.value = value;
  }

  /**
   * Returns the value stored in this cell.
   *
   * @return the stored value
   */
  public IValue get() {
    return value;
  }

  /**
   * Replaces the value stored in this cell.
   *
   * @param value the new value
   *
   * @throws NullArgumentException if {@code value} is null
   */
  public void set(IValue value) {
    if (value == null) throw new NullArgumentException("value");
    this.value = value;
  }
}