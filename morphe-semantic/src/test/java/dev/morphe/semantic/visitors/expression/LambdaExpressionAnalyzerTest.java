package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.declaration.Parameter;
import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LambdaExpressionAnalyzerTest {

  private LambdaExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new LambdaExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new LambdaExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    Parameter param = new Parameter("x", PrimitiveType.INTEGER);
    LiteralExpression body = new LiteralExpression(dummyRange, 0);
    LambdaExpression lambdaExpr = new LambdaExpression(dummyRange, List.of(param), body);
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(lambdaExpr, null));
  }

  @Test
  void succeedsWithValidLambdaExpression() {
    Parameter param = new Parameter("x", PrimitiveType.INTEGER);
    LiteralExpression body = new LiteralExpression(dummyRange, 42);
    LambdaExpression lambdaExpr = new LambdaExpression(dummyRange, List.of(param), body);
    IASTType resultType = analyzer.analyze(lambdaExpr, context);
    assertNotNull(resultType);
    assertInstanceOf(FunctionType.class, resultType);
    FunctionType funcType = (FunctionType) resultType;
    assertEquals(1, funcType.parameterTypes().size());
    assertEquals(PrimitiveType.INTEGER, funcType.parameterTypes().get(0));
    assertEquals(PrimitiveType.INTEGER, funcType.returnType());
  }
}