package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.IfExpression;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleIfBranchesException;
import dev.morphe.semantic.exception.expression.InvalidIfConditionException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

/**
 * Performs semantic analysis of if-expressions in Morphe programs.
 *
 * <p>An if-expression evaluates a condition followed by a then-branch and
 * an else-branch. This analyzer verifies that the condition expression yields a
 * boolean type, analyzes both branches, ensures their types are mutually
 * compatible according to Morphe's type rules, and returns the resulting type
 * of the branches.
 * </p>
 */
public final class IfExpressionAnalyzer {

  /** The expression visitor used to analyze the condition and branch expressions. */
  private final SemanticExpressionVisitor visitor;

  /**
   * Creates a new if-expression analyzer using the specified expression visitor.
   *
   * @param visitor the visitor used to analyze the condition and branch expressions
   * @throws NullSemanticArgumentException if {@code visitor} is {@code null}
   */
  public IfExpressionAnalyzer(SemanticExpressionVisitor visitor) {
    if (visitor == null) throw new NullSemanticArgumentException("visitor");
    this.visitor = visitor;
  }

  /**
   * Analyzes an if-expression within the given semantic context.
   *
   * @param expression the if-expression being analyzed
   * @param context the shared semantic analysis context
   * @return the resolved type of the if-expression branches
   * @throws NullSemanticArgumentException if {@code expression} or {@code context} is {@code null}
   * @throws InvalidIfConditionException if the condition expression does not evaluate to a boolean type
   * @throws IncompatibleIfBranchesException if the then-branch and else-branch types are incompatible
   */
  public IASTType analyze(IfExpression expression, SemanticContext context) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    if (context == null) throw new NullSemanticArgumentException("context");
    IASTType conditionType = expression.condition().accept(visitor, context).type();
    if (conditionType != PrimitiveType.BOOLEAN) throw new InvalidIfConditionException(conditionType);
    IASTType thenType = expression.thenBranch().accept(visitor, context).type();
    IASTType elseType = expression.elseBranch().accept(visitor, context).type();
    if (!context.checker().areCompatible(thenType, elseType))
      throw new IncompatibleIfBranchesException(thenType, elseType);
    return thenType;
  }
}