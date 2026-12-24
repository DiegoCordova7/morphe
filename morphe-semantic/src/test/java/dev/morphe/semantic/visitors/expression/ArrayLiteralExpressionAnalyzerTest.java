package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.ArrayLiteralExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.ArrayType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArrayElementTypeException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayLiteralExpressionAnalyzerTest {

  private SemanticExpressionVisitor visitor;
  private ArrayLiteralExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    visitor = new SemanticExpressionVisitor();
    analyzer = new ArrayLiteralExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new ArrayLiteralExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    ArrayLiteralExpression literalExpr = new ArrayLiteralExpression(dummyRange, List.of(new LiteralExpression(dummyRange, 1)));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(literalExpr, null));
  }

  @Test
  void throwsExceptionWhenExpectedTypeIsNotAnArray() {
    context.expectedType(PrimitiveType.INTEGER);
    ArrayLiteralExpression literalExpr = new ArrayLiteralExpression(dummyRange, List.of(new LiteralExpression(dummyRange, 1)));
    assertThrows(InvalidArrayElementTypeException.class, () -> analyzer.analyze(literalExpr, context));
  }

  @Test
  void throwsExceptionWhenElementTypeIsMismatched() {
    context.expectedType(new ArrayType(PrimitiveType.INTEGER));
    ArrayLiteralExpression literalExpr = new ArrayLiteralExpression(dummyRange, List.of(new LiteralExpression(dummyRange, "invalid")));
    assertThrows(InvalidArrayElementTypeException.class, () -> analyzer.analyze(literalExpr, context));
  }

  @Test
  void succeedsWithValidArrayLiteral() {
    context.expectedType(new ArrayType(PrimitiveType.INTEGER));
    ArrayLiteralExpression literalExpr = new ArrayLiteralExpression(
        dummyRange, List.of(new LiteralExpression(dummyRange, 1), new LiteralExpression(dummyRange, 2))
    );
    IASTType resolvedType = analyzer.analyze(literalExpr, context);
    assertEquals(context.expectedType(), resolvedType);
  }
}