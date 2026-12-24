package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.AttemptExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleAttemptResultException;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttemptExpressionAnalyzerTest {

  private AttemptExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    analyzer = new AttemptExpressionAnalyzer();
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    SemanticExpressionVisitor exprVisitor = new SemanticExpressionVisitor();
    SemanticStatementVisitor stmtVisitor = new SemanticStatementVisitor(exprVisitor);
    context.expressionVisitor(exprVisitor);
    context.statementVisitor(stmtVisitor);
  }

  @Test
  void nullArgumentsThrowException() {
    BlockStatement body = new BlockStatement(dummyRange, List.of());
    LiteralExpression fallback = new LiteralExpression(dummyRange, 0);
    AttemptExpression attemptExpr = new AttemptExpression(dummyRange, body, fallback, List.of());
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(attemptExpr, null));
  }

  @Test
  void throwsExceptionWhenBodyAndFallbackTypesAreIncompatible() {
    BlockStatement body = new BlockStatement(dummyRange, List.of(
        new ExpressionStatement(dummyRange, new LiteralExpression(dummyRange, 42))
    ));
    LiteralExpression fallback = new LiteralExpression(dummyRange, "fallback");
    AttemptExpression attemptExpr = new AttemptExpression(dummyRange, body, fallback, List.of());
    assertThrows(IncompatibleAttemptResultException.class, () -> analyzer.analyze(attemptExpr, context));
  }

  @Test
  void succeedsWhenBodyAndFallbackTypesAreCompatible() {
    BlockStatement body = new BlockStatement(dummyRange, List.of(
        new ExpressionStatement(dummyRange, new LiteralExpression(dummyRange, 42))
    ));
    LiteralExpression fallback = new LiteralExpression(dummyRange, 0);
    AttemptExpression attemptExpr = new AttemptExpression(dummyRange, body, fallback, List.of());
    ExpressionResult result = analyzer.analyze(attemptExpr, context);
    assertNotNull(result);
  }
}