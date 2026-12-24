package dev.morphe.vm.exception.internal.type;

import dev.morphe.runtime.value.IValue;

/**
 * Thrown when an unsupported numeric value implementation is encountered internally by the VM.
 */
public final class UnsupportedNumericValueException extends ExpectedTypeValueException {

  /**
   * Creates an unsupported numeric value internal exception.
   *
   * @param value the unsupported value instance
   */
  public UnsupportedNumericValueException(IValue value) {
    super("Unsupported numeric value implementation: %s", value);
  }
}