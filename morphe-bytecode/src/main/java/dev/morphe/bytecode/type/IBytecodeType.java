package dev.morphe.bytecode.type;

/**
 * Represents a type known by the Morphe bytecode layer.
 *
 * <p>
 * Bytecode types describe type information encoded in a compiled
 * program independently of the runtime type system.
 * </p>
 *
 * <p>
 * Implementations define the specific type information represented by
 * the bytecode program, while {@link #kind()} identifies its general
 * category.
 * </p>
 */
public interface IBytecodeType {

  /**
   * Returns the general category of this bytecode type.
   *
   * @return the bytecode type kind
   */
  BytecodeTypeKind kind();
}