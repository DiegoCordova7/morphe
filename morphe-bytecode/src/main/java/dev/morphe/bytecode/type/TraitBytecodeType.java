package dev.morphe.bytecode.type;

import dev.morphe.bytecode.exception.argument.NullArgumentException;

import java.util.List;

/**
 * Represents a trait type declaration in a bytecode program.
 *
 * <p>
 *  A trait bytecode type defines a reusable set of named field types that
 *  can be referenced by index in the program's type table during execution.
 * </p>
 */
public final class TraitBytecodeType implements IBytecodeType {

  /** The unique name of the trait. */
  private final String name;

  /** The list of fields declared by this trait. */
  private final List<TraitBytecodeField> fields;

  /**
   * Constructs a new {@code TraitBytecodeType} with the specified name and fields.
   *
   * @param name the name of the trait
   * @param fields the list of fields comprising the trait
   * @throws NullArgumentException if {@code name}, {@code fields}, or any field is {@code null}
   */
  public TraitBytecodeType(String name, List<TraitBytecodeField> fields) {
    if (name == null) throw new NullArgumentException("name");
    if (fields == null) throw new NullArgumentException("fields");
    fields.forEach(field -> { if (field == null) throw new NullArgumentException("field"); });
    this.name = name;
    this.fields = List.copyOf(fields);
  }

  /**
   * Returns the name of this trait bytecode type.
   *
   * @return the trait name
   */
  public String name() {
    return name;
  }

  /**
   * Returns the list of fields declared by this trait.
   *
   * @return an immutable list of trait bytecode fields
   */
  public List<TraitBytecodeField> fields() {
    return fields;
  }

  /**
   * Returns the general category of this bytecode type.
   *
   * @return {@link BytecodeTypeKind#TRAIT}
   */
  @Override
  public BytecodeTypeKind kind() {
    return BytecodeTypeKind.TRAIT;
  }

  /**
   * Represents a single field declaration within a {@link TraitBytecodeType}.
   */
  public record TraitBytecodeField(String name, IBytecodeType type) {

    /**
     * Represents a single field declaration within a {@link TraitBytecodeType}.
     *
     * @param name the name of the field
     * @param type the bytecode type of the field
     * @throws NullArgumentException if {@code name} or {@code type} is {@code null}
     */
    public TraitBytecodeField {
      if (name == null) throw new NullArgumentException("name");
      if (type == null) throw new NullArgumentException("type");
    }
  }
}