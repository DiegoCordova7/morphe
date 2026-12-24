package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.ast.type.NullType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LiteralExpressionAnalyzerTest {

  private final LiteralExpressionAnalyzer analyzer = new LiteralExpressionAnalyzer();
  private final SourceRange range =  new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));

  @Test
  void shouldResolveIntegerLiteral() {
    LiteralExpression expression = new LiteralExpression(range, 42);
    IASTType type = analyzer.analyze(expression);
    assertEquals(PrimitiveType.INTEGER, type);
  }

  @Test
  void shouldResolveDoubleLiteral() {
    LiteralExpression expression = new LiteralExpression(range, 3.14);
    IASTType type = analyzer.analyze(expression);
    assertEquals(PrimitiveType.DOUBLE, type);
  }

  @Test
  void shouldResolveStringLiteral() {
    LiteralExpression expression = new LiteralExpression(range, "hello");
    IASTType type = analyzer.analyze(expression);
    assertEquals(PrimitiveType.STRING, type);
  }

  @Test
  void shouldResolveBooleanLiteral() {
    LiteralExpression expression = new LiteralExpression(range, true);
    IASTType type = analyzer.analyze(expression);
    assertEquals(PrimitiveType.BOOLEAN, type);
  }

  @Test
  void shouldResolveNullLiteral() {
    LiteralExpression expression = new LiteralExpression(range, null);
    IASTType type = analyzer.analyze(expression);
    assertEquals(NullType.NULL, type);
  }

  @Test
  void shouldRejectNullExpression() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null));
  }
}