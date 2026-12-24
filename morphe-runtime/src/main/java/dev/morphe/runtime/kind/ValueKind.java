package dev.morphe.runtime.kind;

/**
 * Represents the kind of a runtime value in Morphe.
 *
 * <p>Each constant identifies the broad category of value represented by a
 * runtime value.</p>
 */
public enum ValueKind {

  /**
   * Represents an integer value.
   */
  INTEGER,

  /**
   * Represents a double-precision floating-point value.
   */
  DOUBLE,

  /**
   * Represents a boolean value.
   */
  BOOLEAN,

  /**
   * Represents a string value.
   */
  STRING,

  /**
   * Represents an array value.
   */
  ARRAY,

  /**
   * Represents a composite value.
   */
  COMPOSITE,

  /**
   * Represents a reference to another runtime value.
   */
  REFERENCE,

  /**
   * Represents the absence of a runtime value.
   */
  NULL,

  /**
   * Represents a function value.
   */
  FUNCTION
}