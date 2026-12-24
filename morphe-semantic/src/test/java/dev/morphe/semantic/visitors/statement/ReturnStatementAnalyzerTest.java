package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.ReturnStatement;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.InvalidReturnTypeException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReturnStatementAnalyzerTest {

  private ReturnStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SourceRange dummyRange;
  private ReturnStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new ReturnStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyStatement = new ReturnStatement(dummyRange, null);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, exprVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, null, exprVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, context, null));
  }

  @Test
  void succeedsWhenReturningVoidWithoutExpectedType() {
    StatementResult result = analyzer.analyze(dummyStatement, context, exprVisitor);
    assertNotNull(result);
    assertTrue(result.alwaysReturns());
  }

  @Test
  void throwsExceptionWhenReturningVoidWithExpectedType() {
    context.expectedType(PrimitiveType.INTEGER);
    assertThrows(InvalidReturnTypeException.class, () -> analyzer.analyze(dummyStatement, context, exprVisitor));
  }

  @Test
  void succeedsWhenExpressionMatchesExpectedType() {
    context.expectedType(PrimitiveType.INTEGER);
    ReturnStatement returnWithValue = new ReturnStatement(dummyRange, new LiteralExpression(dummyRange, 42));
    StatementResult result = analyzer.analyze(returnWithValue, context, exprVisitor);
    assertNotNull(result);
    assertTrue(result.alwaysReturns());
  }

  @Test
  void throwsExceptionWhenExpressionIncompatibleWithExpectedType() {
    context.expectedType(PrimitiveType.BOOLEAN);
    ReturnStatement returnWithValue = new ReturnStatement(dummyRange, new LiteralExpression(dummyRange, 42));
    assertThrows(InvalidReturnTypeException.class, () -> analyzer.analyze(returnWithValue, context, exprVisitor));
  }
}