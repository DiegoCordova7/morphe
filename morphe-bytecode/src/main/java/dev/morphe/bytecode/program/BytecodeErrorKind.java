package dev.morphe.bytecode.program;

/**
 * Identifies the kinds of execution errors that can be handled by an
 * {@link AttemptRegion}.
 *
 * <p>
 * These values represent error categories at the bytecode level and are
 * independent from the concrete exception types used by the virtual machine.
 * </p>
 */
public enum BytecodeErrorKind {

  /**
   * Indicates an attempt to divide a numeric value by zero.
   */
  DIVISION_BY_ZERO,

  /**
   * Indicates an attempt to calculate the modulo of a numeric value by zero.
   */
  MODULO_BY_ZERO,

  /**
   * Indicates an array access using an invalid index.
   */
  INVALID_ARRAY_INDEX
}