package dev.morphe.runtime.value;

import dev.morphe.runtime.kind.ValueKind;

/**
 * Represents a runtime value in Morphe.
 *
 * <p>Every value exposes its runtime kind through {@link #kind()}.</p>
 */
public interface IValue {

  /**
   * Returns the runtime kind of this value.
   *
   * @return the value kind
   */
  ValueKind kind();
}