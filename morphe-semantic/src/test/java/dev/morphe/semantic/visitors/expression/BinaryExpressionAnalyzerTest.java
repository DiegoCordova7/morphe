package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.BinaryExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.operator.BinaryOperator;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidBinaryOperandException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryExpressionAnalyzerTest {

  private BinaryExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new BinaryExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new BinaryExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    LiteralExpression left = new LiteralExpression(dummyRange, 1);
    LiteralExpression right = new LiteralExpression(dummyRange, 2);
    BinaryExpression binaryExpr = new BinaryExpression(dummyRange, left, BinaryOperator.ADD, right);
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(binaryExpr, null));
  }

  @Test
  void throwsExceptionWhenOperandsAreInvalidForOperator() {
    LiteralExpression left = new LiteralExpression(dummyRange, 1);
    LiteralExpression right = new LiteralExpression(dummyRange, true);
    BinaryExpression binaryExpr = new BinaryExpression(dummyRange, left, BinaryOperator.ADD, right);
    assertThrows(InvalidBinaryOperandException.class, () -> analyzer.analyze(binaryExpr, context));
  }

  @Test
  void succeedsWithValidBinaryExpression() {
    LiteralExpression left = new LiteralExpression(dummyRange, 1);
    LiteralExpression right = new LiteralExpression(dummyRange, 2);
    BinaryExpression binaryExpr = new BinaryExpression(dummyRange, left, BinaryOperator.ADD, right);
    var resultType = analyzer.analyze(binaryExpr, context);
    assertNotNull(resultType);
  }
}