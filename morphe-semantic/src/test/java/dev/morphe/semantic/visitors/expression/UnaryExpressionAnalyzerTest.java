package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.UnaryExpression;
import dev.morphe.ast.operator.UnaryOperator;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidUnaryOperandException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnaryExpressionAnalyzerTest {

  private UnaryExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new UnaryExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new UnaryExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.MINUS, new LiteralExpression(dummyRange, 1));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(expr, null));
  }

  @Test
  void throwsExceptionWhenMinusOperandIsInvalid() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.MINUS, new LiteralExpression(dummyRange, true));
    assertThrows(InvalidUnaryOperandException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenNotOperandIsInvalid() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.NOT, new LiteralExpression(dummyRange, 42));
    assertThrows(InvalidUnaryOperandException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithValidIntegerMinusExpression() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.MINUS, new LiteralExpression(dummyRange, 10));
    IASTType resultType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.INTEGER, resultType);
  }

  @Test
  void succeedsWithValidDoubleMinusExpression() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.MINUS, new LiteralExpression(dummyRange, 10.5));
    IASTType resultType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.DOUBLE, resultType);
  }

  @Test
  void succeedsWithValidBooleanNotExpression() {
    UnaryExpression expr = new UnaryExpression(dummyRange, UnaryOperator.NOT, new LiteralExpression(dummyRange, true));
    IASTType resultType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.BOOLEAN, resultType);
  }
}