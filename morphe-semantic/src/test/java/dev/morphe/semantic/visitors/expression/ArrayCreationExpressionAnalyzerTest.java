package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.ArrayCreationExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.ArrayType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArrayDimensionTypeException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayCreationExpressionAnalyzerTest {

  private SemanticExpressionVisitor visitor;
  private ArrayCreationExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    visitor = new SemanticExpressionVisitor();
    analyzer = new ArrayCreationExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new ArrayCreationExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    ArrayCreationExpression creationExpr = new ArrayCreationExpression(
        dummyRange, PrimitiveType.INTEGER, List.of(new LiteralExpression(dummyRange, 10))
    );
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(creationExpr, null));
  }

  @Test
  void throwsExceptionWhenDimensionIsNotAnInteger() {
    ArrayCreationExpression creationExpr = new ArrayCreationExpression(
        dummyRange, PrimitiveType.INTEGER, List.of(new LiteralExpression(dummyRange, "invalid_dimension"))
    );
    assertThrows(InvalidArrayDimensionTypeException.class, () -> analyzer.analyze(creationExpr, context));
  }

  @Test
  void succeedsWithSingleDimensionArrayCreation() {
    ArrayCreationExpression creationExpr = new ArrayCreationExpression(
        dummyRange, PrimitiveType.INTEGER, List.of(new LiteralExpression(dummyRange, 5))
    );
    IASTType resultType = analyzer.analyze(creationExpr, context);
    assertInstanceOf(ArrayType.class, resultType);
    assertEquals(PrimitiveType.INTEGER, ((ArrayType) resultType).elementType());
  }

  @Test
  void succeedsWithMultiDimensionalArrayCreation() {
    ArrayCreationExpression creationExpr = new ArrayCreationExpression(
        dummyRange, PrimitiveType.INTEGER, List.of(new LiteralExpression(dummyRange, 5), new LiteralExpression(dummyRange, 10))
    );
    IASTType resultType = analyzer.analyze(creationExpr, context);
    assertInstanceOf(ArrayType.class, resultType);
    IASTType innerType = ((ArrayType) resultType).elementType();
    assertInstanceOf(ArrayType.class, innerType);
    assertEquals(PrimitiveType.INTEGER, ((ArrayType) innerType).elementType());
  }
}