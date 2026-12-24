package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionStatementAnalyzerTest {

  private ExpressionStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor visitor;
  private ExpressionStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new ExpressionStatementAnalyzer();
    context = new SemanticContext();
    visitor = new SemanticExpressionVisitor();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyStatement = new ExpressionStatement(dummyRange, new LiteralExpression(dummyRange, 42));
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, null, visitor));
  }

  @Test
  void succeedsWhenAnalyzingValidExpressionStatement() {
    StatementResult result = analyzer.analyze(dummyStatement, context, visitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }
}