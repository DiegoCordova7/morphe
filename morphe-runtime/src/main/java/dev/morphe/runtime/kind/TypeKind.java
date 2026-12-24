package dev.morphe.runtime.kind;

/**
 * Represents the kind of a type in the Morphe runtime.
 *
 * <p>Each constant identifies a broad category of runtime type and is used
 * to distinguish primitive, structural, and callable types.</p>
 */
public enum TypeKind {

  /**
   * Represents the {@code Integer} primitive type.
   */
  INTEGER,

  /**
   * Represents the {@code Double} primitive type.
   */
  DOUBLE,

  /**
   * Represents the {@code Boolean} primitive type.
   */
  BOOLEAN,

  /**
   * Represents the {@code String} primitive type.
   */
  STRING,

  /**
   * Represents an array type.
   */
  ARRAY,

  /**
   * Represents a composite type.
   */
  COMPOSITE,

  /**
   * Represents the {@code null} type.
   */
  NULL,

  /**
   * Represents a trait type.
   */
  TRAIT,
  /**
   * Represents a function type.
   */
  FUNCTION
}