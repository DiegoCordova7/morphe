package dev.morphe.ast.type;

/**
 * Represents the general categories of types available in the
 * Morphe abstract syntax tree.
 */
public enum ASTTypeKind {
  /** Primitive types (e.g., integer, boolean). */
  PRIMITIVE,

  /** Array collection types. */
  ARRAY,

  /** Function callable types. */
  FUNCTION,

  /** User-defined or reference named types. */
  NAMED,

  /** Composite structured types. */
  COMPOSITE,

  /** Trait types. */
  TRAIT,

  /** Type representing error states. */
  ERROR,

  /** Universal type that can hold any value. */
  ANY,

  /** Null type representation. */
  NULL
}