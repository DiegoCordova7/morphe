package dev.morphe.ast.type;

import dev.morphe.ast.exception.argument.NullArgumentException;

import java.util.List;
import java.util.Objects;

/**
 * Represents a trait type in the Morphe abstract syntax tree.
 *
 * <p>A trait type describes a named collection of typed fields representing
 * a structural contract. Trait types are part of the AST type system and
 * are independent from the bytecode and runtime type systems.
 * </p>
 */
public final class TraitType implements IASTType {

  /** The name of this trait type. */
  private final String name;

  /** The immutable list of fields defining this trait type. */
  private final List<TraitField> fields;

  /** A flag indicating whether this trait type is immutable. */
  private final boolean immutable;

  /**
   * Creates a mutable trait type.
   *
   * @param name the name of the trait type
   * @param fields the fields declared by the trait type
   * @throws NullArgumentException if {@code name} or {@code fields} is null,
   *         or if any field is null
   */
  public TraitType(String name, List<TraitField> fields) {
    this(name, fields, false);
  }

  /**
   * Creates a trait type with the specified immutability flag.
   *
   * @param name the name of the trait type
   * @param fields the fields declared by the trait type
   * @param immutable true if this trait type is immutable, false otherwise
   * @throws NullArgumentException if {@code name} or {@code fields} is null,
   *         or if any field is null
   */
  public TraitType(String name, List<TraitField> fields, boolean immutable) {
    if (name == null) throw new NullArgumentException("name");
    if (fields == null) throw new NullArgumentException("fields");
    if (fields.stream().anyMatch(Objects::isNull)) throw new NullArgumentException("field");
    this.name = name;
    this.fields = List.copyOf(fields);
    this.immutable = immutable;
  }

  /**
   * Returns the name of this trait type.
   *
   * @return the trait type name
   */
  public String name() {
    return name;
  }

  /**
   * Returns the fields declared by this trait type.
   *
   * @return an immutable list of trait fields
   */
  public List<TraitField> fields() {
    return fields;
  }

  /**
   * Returns the general kind of this AST type.
   *
   * @return {@link ASTTypeKind#TRAIT}
   */
  @Override
  public ASTTypeKind kind() {
    return ASTTypeKind.TRAIT;
  }

  /**
   * Indicates whether this trait type is marked as immutable (constant).
   *
   * @return true if the trait type is immutable, false otherwise
   */
  @Override
  public boolean isImmutable() {
    return immutable;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof TraitType that)) return false;
    return immutable == that.immutable && name.equals(that.name) && fields.equals(that.fields);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, fields, immutable);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    if (immutable) sb.append("#");
    sb.append("trait ").append(name).append(" { ")
        .append(String.join("; ", fields.stream().map(Object::toString)
            .toList())).append(" }");
    return sb.toString();
  }

  /**
   * Represents a typed field belonging to a trait type.
   *
   * <p>A trait field associates a name with an AST type within a trait contract.
   * </p>
   *
   * @param name the field name
   * @param type the field AST type
   */
  public record TraitField(String name, IASTType type) {

    /**
     * Creates a trait field.
     *
     * @param name the field name
     * @param type the field AST type
     * @throws NullArgumentException if {@code name} or {@code type} is null
     */
    public TraitField {
      if (name == null) throw new NullArgumentException("name");
      if (type == null) throw new NullArgumentException("type");
    }

    @Override
    public String toString() {
      return name + " : " + type;
    }
  }
}