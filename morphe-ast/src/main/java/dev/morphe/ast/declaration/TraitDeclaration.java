package dev.morphe.ast.declaration;

import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.exception.argument.NullArgumentException;
import dev.morphe.ast.type.TraitType;
import dev.morphe.ast.visitor.IDeclarationVisitor;

import java.util.List;

/**
 * Represents a trait declaration in the Morphe abstract syntax tree.
 *
 * <p>
 *   A trait declaration defines a named structural contract consisting of
 *   a collection of required field definitions.
 * </p>
 */
public final class TraitDeclaration implements IDeclaration {

  /** The source code range spanned by this declaration. */
  private final SourceRange range;

  /** The unique name of the trait. */
  private final String name;

  /** The list of required fields defined by the trait. */
  private final List<TraitType.TraitField> fields;

  /**
   * Constructs a new {@code TraitDeclaration} with the specified source range, name, and fields.
   *
   * @param range the source code range spanned by this declaration
   * @param name the unique name of the trait
   * @param fields the immutable list of fields required by the trait
   * @throws NullArgumentException if {@code range}, {@code name}, {@code fields}, or any field is {@code null}
   */
  public TraitDeclaration(SourceRange range, String name, List<TraitType.TraitField> fields) {
    if (range == null) throw new NullArgumentException("range");
    if (name == null) throw new NullArgumentException("name");
    if (fields == null) throw new NullArgumentException("fields");
    fields.forEach(field -> {
      if (field == null) throw new NullArgumentException("field");
    });
    this.range = range;
    this.name = name;
    this.fields = List.copyOf(fields);
  }

  /**
   * Returns the source code range spanned by this declaration.
   *
   * @return the source range
   */
  @Override
  public SourceRange range() {
    return range;
  }

  /**
   * Returns the name of the trait.
   *
   * @return the trait name
   */
  public String name() {
    return name;
  }

  /**
   * Returns an immutable list of fields required by this trait.
   *
   * @return the trait fields
   */
  public List<TraitType.TraitField> fields() {
    return fields;
  }

  /**
   * Accepts a declaration visitor and dispatches this declaration to
   * the appropriate visitor operation.
   *
   * @param visitor the visitor processing this declaration
   * @param context the operational context passed through the traversal
   * @param <C> the type of the operational context
   * @return always {@code null}
   */
  @Override
  public <C> Void accept(IDeclarationVisitor<C> visitor, C context) {
    return visitor.visit(this, context);
  }
}