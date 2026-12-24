package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.MatchStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchStatementAnalyzerTest {

  private MatchStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SemanticPatternVisitor patternVisitor;
  private SemanticStatementVisitor statementVisitor;
  private MatchStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new MatchStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    patternVisitor = new SemanticPatternVisitor();
    statementVisitor = new SemanticStatementVisitor(exprVisitor);
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyStatement = new MatchStatement(dummyRange, new LiteralExpression(dummyRange, 10), List.of());
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () ->
        analyzer.analyze(null, context, exprVisitor, patternVisitor, statementVisitor)
    );
    assertThrows(NullSemanticArgumentException.class, () ->
        analyzer.analyze(dummyStatement, null, exprVisitor, patternVisitor, statementVisitor)
    );
  }

  @Test
  void succeedsWhenMatchStatementHasNoCases() {
    StatementResult result = analyzer.analyze(dummyStatement, context, exprVisitor, patternVisitor, statementVisitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }
}