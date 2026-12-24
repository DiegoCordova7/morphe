package dev.morphe.bytecode.constants;

/**
 * Represents an immutable literal value stored in a Morphe bytecode
 * constant pool.
 *
 * <p>
 * Constants are referenced by bytecode instructions through their
 * index in the constant pool. They are independent from runtime values;
 * the virtual machine is responsible for converting them into the
 * corresponding runtime representation during execution.
 * </p>
 */
public sealed interface IConstant permits
    IntegerConstant, DoubleConstant,
    StringConstant, BooleanConstant {}