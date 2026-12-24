package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.IfStatement;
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

class IfStatementAnalyzerTest {

  private IfStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SemanticStatementVisitor statementVisitor;
  private SourceRange dummyRange;
  private IfStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new IfStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    statementVisitor = new SemanticStatementVisitor(exprVisitor);
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    BlockStatement dummyBranch = new BlockStatement(dummyRange, List.of());
    dummyStatement = new IfStatement(dummyRange, new LiteralExpression(dummyRange, 42), dummyBranch, null);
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
  void succeedsWhenConditionIsBooleanWithoutElse() {
    BlockStatement branch = new BlockStatement(dummyRange, List.of());
    IfStatement validStatement = new IfStatement(dummyRange, new LiteralExpression(dummyRange, true), branch, null);
    StatementResult result = analyzer.analyze(validStatement, context, exprVisitor, statementVisitor);
    assertNotNull(result);
    assertFalse(result.alwaysReturns());
  }
}