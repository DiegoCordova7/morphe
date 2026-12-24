package dev.morphe.semantic.visitors;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SemanticExpressionVisitorTest {

  private SemanticExpressionVisitor visitor;
  private SemanticContext context;
  private LiteralExpression dummyExpression;

  @BeforeEach
  void setUp() {
    visitor = new SemanticExpressionVisitor();
    context = new SemanticContext();
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyExpression = new LiteralExpression(range, 42);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> visitor.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> visitor.analyze(dummyExpression, null));
  }

  @Test
  void analyzesLiteralExpressionSuccessfully() {
    ExpressionResult result = visitor.analyze(dummyExpression, context);
    assertNotNull(result);
    assertEquals(context.expressionResult(dummyExpression), result);
  }
}