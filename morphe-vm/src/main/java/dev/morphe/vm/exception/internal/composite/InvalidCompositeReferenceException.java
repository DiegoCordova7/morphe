package dev.morphe.vm.exception.internal.composite;

import dev.morphe.runtime.value.reference.ReferenceValue;
import dev.morphe.vm.exception.internal.VMInternalException;

/**
 * Thrown when a heap reference points to a value that is not a composite value
 * when a composite value was expected.
 */
public final class InvalidCompositeReferenceException extends VMInternalException {

  /**
   * Creates a new invalid composite reference exception for the specified heap address.
   *
   * @param references the for the invalid composite
   */
  public InvalidCompositeReferenceException(ReferenceValue references) {
    super("Reference at heap address " + references.address() + " does not point to a composite value");
  }
}