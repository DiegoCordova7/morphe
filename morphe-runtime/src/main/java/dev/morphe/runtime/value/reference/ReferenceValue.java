package dev.morphe.runtime.value.reference;

import dev.morphe.runtime.kind.ValueKind;
import dev.morphe.runtime.value.IValue;

/**
 * Represents a reference to a runtime value stored in the VM heap.
 *
 * <p>
 * A reference value does not contain the referenced runtime object itself.
 * Instead, it contains the heap address used by the virtual machine to
 * locate that object.
 * </p>
 */
public final class ReferenceValue implements IValue {

  /**
   * The memory address referenced by this value.
   */
  private final int address;

  /**
   * Creates a reference to the specified heap address.
   *
   * @param address the heap address referenced by this value
   */
  public ReferenceValue(int address) {
    this.address = address;
  }

  /**
   * Returns the referenced heap address.
   *
   * @return the heap address
   */
  public int address() {
    return address;
  }

  /**
   * Returns the runtime kind of this value.
   *
   * @return {@link ValueKind#REFERENCE}
   */
  @Override
  public ValueKind kind() {
    return ValueKind.REFERENCE;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof ReferenceValue other)) return false;
    return address == other.address;
  }

  @Override
  public int hashCode() {
    return Integer.hashCode(address);
  }

  @Override
  public String toString() {
    return "Reference(" + address + ")";
  }
}