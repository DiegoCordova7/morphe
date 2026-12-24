package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.statement.BreakStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.InvalidBreakContextException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.scope.Scope;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.visitors.context.SemanticContext;

import static dev.morphe.semantic.visitors.validator.SemanticArgumentValidator.validateArguments;

/**
 * Performs semantic analysis of {@link BreakStatement} nodes.
 *
 * <p>A break statement is valid only when it appears inside a breakable
 * control-flow construct. In Morphe, loops provide such a context.</p>
 */
public final class BreakStatementAnalyzer {

  /**
   * Analyzes a break statement.
   *
   * @param statement the break statement to analyze
   * @param context the shared semantic analysis context
   * @return a statement result indicating whether the statement always returns (always {@code false})
   * @throws NullSemanticArgumentException if an argument is null
   * @throws InvalidBreakContextException if the statement is not inside
   *     a loop
   */
  public StatementResult analyze(BreakStatement statement, SemanticContext context) {
    validateArguments(statement, "statement", context);
    Scope scope = context.scope();
    while (scope != null) {
      if (scope.kind() == ScopeKind.LOOP) return new StatementResult(false);
      scope = scope.parent();
    }
    throw new InvalidBreakContextException();
  }
}