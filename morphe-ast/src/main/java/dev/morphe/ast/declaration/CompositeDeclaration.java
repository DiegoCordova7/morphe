package dev.morphe.ast.declaration;

import dev.morphe.ast.exception.argument.NullArgumentException;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.TraitType;
import dev.morphe.ast.visitor.IDeclarationVisitor;

import java.util.List;
import java.util.Objects;

/**
 * Represents a composite type declaration in the Morphe abstract syntax tree.
 *
 * <p>A composite declaration introduces a named composite type, optionally
 * implementing traits, and defines the fields that make up its structure.
 * </p>
 */
public final class CompositeDeclaration implements IDeclaration {

  /** The source range corresponding to this declaration in the source code. */
  private final SourceRange range;

  /** The name of the composite declaration. */
  private final String name;

  /** The immutable list of trait types associated with this composite. */
  private final List<TraitType> traits;

  /** The immutable list of fields declared within this composite type. */
  private final List<CompositeType.CompositeField> fields;

  /**
   * Creates a composite declaration without traits.
   *
   * @param range the source range occupied by the declaration
   * @param name the name introduced by the declaration
   * @param fields the fields declared by the composite
   * @throws NullArgumentException if {@code range}, {@code name}, or
   *         {@code fields} is null, or if any field is null
   */
  public CompositeDeclaration(SourceRange range, String name, List<CompositeType.CompositeField> fields) {
    this(range, name, List.of(), fields);
  }

  /**
   * Creates a composite declaration with traits and fields.
   *
   * @param range the source range occupied by the declaration
   * @param name the name introduced by the declaration
   * @param traits the trait types associated with the composite
   * @param fields the fields declared by the composite
   * @throws NullArgumentException if {@code range}, {@code name}, {@code traits}, or
   *         {@code fields} is null, or if any trait or field is null
   */
  public CompositeDeclaration(SourceRange range, String name, List<TraitType> traits, List<CompositeType.CompositeField> fields) {
    if (range == null) throw new NullArgumentException("range");
    if (name == null) throw new NullArgumentException("name");
    if (traits == null) throw new NullArgumentException("traits");
    if (fields == null) throw new NullArgumentException("fields");
    if (traits.stream().anyMatch(Objects::isNull)) throw new NullArgumentException("trait");
    if (fields.stream().anyMatch(Objects::isNull)) throw new NullArgumentException("field");
    this.range = range;
    this.name = name;
    this.traits = List.copyOf(traits);
    this.fields = List.copyOf(fields);
  }

  /**
   * Returns the source range occupied by this declaration.
   *
   * @return the declaration source range
   */
  @Override
  public SourceRange range() {
    return range;
  }

  /**
   * Returns the name introduced by this declaration.
   *
   * @return the composite name
   */
  public String name() {
    return name;
  }

  /**
   * Returns the trait types associated with this composite.
   *
   * @return an immutable list of trait AST types
   */
  public List<TraitType> traits() {
    return traits;
  }

  /**
   * Returns the fields declared by this composite.
   *
   * @return an immutable list of composite fields
   */
  public List<CompositeType.CompositeField> fields() {
    return fields;
  }

  /**
   * Accepts a declaration visitor and dispatches this declaration to the
   * appropriate visitor operation.
   *
   * @param visitor the visitor processing this declaration
   * @param context the operational context passed through the traversal
   * @return always {@code null}
   * @throws NullArgumentException if {@code visitor} is null
   */
  @Override
  public <C> Void accept(IDeclarationVisitor<C> visitor, C context) {
    if (visitor == null) throw new NullArgumentException("visitor");
    return visitor.visit(this, context);
  }
}