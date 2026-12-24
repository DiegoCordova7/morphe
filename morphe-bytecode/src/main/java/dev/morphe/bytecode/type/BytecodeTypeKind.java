package dev.morphe.bytecode.type;

/**
 * Identifies the general kind of a type represented by the
 * Morphe bytecode layer.
 *
 * <p>
 * These values describe bytecode-level type categories and are
 * independent from the runtime type hierarchy.
 * </p>
 */
public enum BytecodeTypeKind {

  /**
   * Represents the absence of a return value.
   *
   * <p>
   * This type is used as the declared return type of functions that do not
   * produce a value. It is not a primitive value type and cannot be used
   * to represent runtime values.
   * </p>
   */
  VOID,

  /**
   * Represents an integer type.
   */
  INTEGER,

  /**
   * Represents a double-precision floating-point type.
   */
  DOUBLE,

  /**
   * Represents a boolean type.
   */
  BOOLEAN,

  /**
   * Represents a string type.
   */
  STRING,

  /**
   * Represents an array type.
   *
   * <p>
   * The element type is provided by the corresponding
   * {@link ArrayBytecodeType}.
   * </p>
   */
  ARRAY,

  /**
   * Represents a composite type.
   *
   * <p>
   * The fields of the composite type are provided by the corresponding
   * {@link CompositeBytecodeType}.
   * </p>
   */
  COMPOSITE,

  /**
   * Represents a trait type.
   *
   * <p>
   *    The fields of the trait type are provided by the corresponding
   *    {@link TraitBytecodeType}.
   * </p>
   */
  TRAIT,

  /**
   * Represents a function type.
   *
   * <p>
   * The parameter types and return type are provided by the
   * corresponding {@link FunctionBytecodeType}.
   * </p>
   */
  FUNCTION
}