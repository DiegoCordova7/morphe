package dev.morphe.ast.statement;

import dev.morphe.ast.exception.argument.NullArgumentException;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.visitor.IStatementVisitor;
import java.util.List;

/**
 * Represents a destructuring statement that unpacks fields from a composite type
 * into local variables.
 */
public final class DestructuringStatement implements IStatement {

  /**
   * The source range corresponding to this destructuring statement in the source code.
   */
  private final SourceRange range;

  /**
   * The name of the type being destructured.
   */
  private final String typeName;

  /**
   * The immutable list of field bindings extracted in this destructuring statement.
   */
  private final List<FieldBinding> bindings;

  /**
   * The expression whose value is being destructured.
   */
  private final IExpression expression;

  /**
   * Creates a new destructuring statement.
   *
   * @param range the source code range of the statement
   * @param typeName the name of the composite type being destructured
   * @param bindings the list of field-to-variable bindings
   * @param expression the expression evaluating to the composite object
   */
  public DestructuringStatement(SourceRange range, String typeName, List<FieldBinding> bindings, IExpression expression) {
    this.range = range;
    this.typeName = typeName;
    this.bindings = bindings;
    this.expression = expression;
  }

  @Override
  public SourceRange range() {
    return range;
  }

  /**
   * Returns the name of the composite type being destructured.
   *
   * @return the type name
   */
  public String typeName() {
    return typeName;
  }

  /**
   * Returns the list of field-to-variable bindings.
   *
   * @return the bindings list
   */
  public List<FieldBinding> bindings() {
    return bindings;
  }

  /**
   * Returns the expression yielding the object to destructure.
   *
   * @return the source expression
   */
  public IExpression expression() {
    return expression;
  }

  /**
   * Accepts a statement visitor and dispatches this statement to the
   * appropriate visitor operation.
   *
   * @param visitor the visitor processing this statement
   * @param <S> the result type produced by the visitor
   * @param <C> the context type passed to the visitor
   * @return the result produced by the visitor
   * @throws NullArgumentException if {@code visitor} is null
   */
  @Override
  public <S, C> S accept(IStatementVisitor<S, C> visitor, C context) {
    if (visitor == null) throw new NullArgumentException("visitor");
    return visitor.visit(this, context);
  }

  /**
   * Represents an individual field binding within a destructuring statement.
   */
  public static class FieldBinding {

    /**
     * The name of the field being bound from the destructured type.
     */
    private final String fieldName;

    /**
     * The name of the local variable assigned to the field value.
     */
    private final String variableName;

    /**
     * Creates a new field binding.
     *
     * @param fieldName the name of the field in the composite type
     * @param variableName the name of the local variable to bind the value to
     */
    public FieldBinding(String fieldName, String variableName) {
      this.fieldName = fieldName;
      this.variableName = variableName;
    }

    /**
     * Returns the name of the field being extracted.
     *
     * @return the field name
     */
    public String fieldName() {
      return fieldName;
    }

    /**
     * Returns the name of the local variable receiving the value.
     *
     * @return the variable name
     */
    public String variableName() {
      return variableName;
    }
  }
}