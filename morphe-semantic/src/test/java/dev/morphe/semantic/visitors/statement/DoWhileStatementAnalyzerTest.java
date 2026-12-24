package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.DoWhileStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidConditionTypeException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DoWhileStatementAnalyzerTest {

  private DoWhileStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SemanticStatementVisitor statementVisitor;
  private SourceRange dummyRange;
  private DoWhileStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new DoWhileStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    statementVisitor = new SemanticStatementVisitor(exprVisitor);
    dummyRange = new SourceRange(
        new SourcePosition(1, 1, 1),
        new SourcePosition(1, 1, 2)
    );
    BlockStatement dummyBody = new BlockStatement(dummyRange, List.of());
    dummyStatement = new DoWhileStatement(dummyRange, dummyBody, new LiteralExpression(dummyRange, 5));
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, exprVisitor, statementVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, null, exprVisitor, statementVisitor));
  }

  @Test
  void throwsExceptionWhenConditionNotBoolean() {
    assertThrows(InvalidConditionTypeException.class, () ->
        analyzer.analyze(dummyStatement, context, exprVisitor, statementVisitor)
    );
  }

  @Test
  void succeedsWhenConditionIsBoolean() {
    BlockStatement validBody = new BlockStatement(dummyRange, List.of());
    DoWhileStatement validStatement = new DoWhileStatement(
        dummyRange, validBody, new LiteralExpression(dummyRange, true)
    );
    StatementResult result = analyzer.analyze(validStatement, context, exprVisitor, statementVisitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }
}