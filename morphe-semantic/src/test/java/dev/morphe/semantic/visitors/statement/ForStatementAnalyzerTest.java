package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ForStatement;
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

class ForStatementAnalyzerTest {

  private ForStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SemanticStatementVisitor statementVisitor;
  private SourceRange dummyRange;
  private ForStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new ForStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    statementVisitor = new SemanticStatementVisitor(exprVisitor);
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyStatement = new ForStatement(
        dummyRange, null, new LiteralExpression(dummyRange, 10), null, new BlockStatement(dummyRange, List.of())
    );
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, exprVisitor, statementVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, null, exprVisitor, statementVisitor));
  }

  @Test
  void throwsExceptionWhenConditionNotBoolean() {
    assertThrows(InvalidConditionTypeException.class, () -> analyzer.analyze(dummyStatement, context, exprVisitor, statementVisitor));
  }

  @Test
  void succeedsWhenConditionIsBoolean() {
    ForStatement validStatement = new ForStatement(
        dummyRange, null, new LiteralExpression(dummyRange, true), null, new BlockStatement(dummyRange, List.of())
    );
    StatementResult result = analyzer.analyze(validStatement, context, exprVisitor, statementVisitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }

  @Test
  void succeedsWhenConditionIsNull() {
    ForStatement noConditionStatement = new ForStatement(
        dummyRange, null, null, null, new BlockStatement(dummyRange, List.of())
    );
    StatementResult result = analyzer.analyze(noConditionStatement, context, exprVisitor, statementVisitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }
}