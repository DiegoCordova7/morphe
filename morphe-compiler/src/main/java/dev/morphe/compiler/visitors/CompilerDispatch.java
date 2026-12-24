package dev.morphe.compiler.visitors;

import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.exception.visitor.NullPatternVisitorException;
import dev.morphe.compiler.exception.visitor.NullStatementVisitorException;

/**
 * Routes and provides centralized access to expression, statement, and pattern visitors
 * during the AST compilation phase.
 */
public final class CompilerDispatch {

  /**
   * The visitor responsible for processing expression nodes.
   */
  private final CompilerExpressionVisitor expressions;

  /**
   * The visitor responsible for processing statement nodes.
   */
  private final CompilerStatementVisitor statements;

  /**
   * The visitor responsible for processing pattern nodes.
   */
  private final CompilerPatternVisitor patterns;

  /**
   * Creates a new compiler dispatch router with the specified expression, statement, and pattern visitors.
   *
   * @param expressions the expression visitor
   * @param statements the statement visitor
   * @param patterns the pattern visitor
   * @throws NullExpressionVisitorException if {@code expressions} is {@code null}
   * @throws NullStatementVisitorException if {@code statements} is {@code null}
   * @throws NullPatternVisitorException if {@code patterns} is {@code null}
   */
  public CompilerDispatch(CompilerExpressionVisitor expressions, CompilerStatementVisitor statements,
                          CompilerPatternVisitor patterns) {
    if (expressions == null) throw new NullExpressionVisitorException();
    if (statements == null) throw new NullStatementVisitorException();
    if (patterns == null) throw new NullPatternVisitorException();
    this.expressions = expressions;
    this.statements = statements;
    this.patterns = patterns;
  }

  /**
   * Returns the expression visitor.
   *
   * @return the expression visitor
   */
  public CompilerExpressionVisitor expressions() {
    return expressions;
  }

  /**
   * Returns the statement visitor.
   *
   * @return the statement visitor
   */
  public CompilerStatementVisitor statements() {
    return statements;
  }

  /**
   * Returns the pattern visitor.
   *
   * @return the pattern visitor
   */
  public CompilerPatternVisitor patterns() {
    return patterns;
  }
}