package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.UpdateExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.operator.UpdateOperator;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidUpdateOperandException;
import dev.morphe.semantic.exception.expression.InvalidUpdateTargetException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateExpressionAnalyzerTest {

  private UpdateExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    analyzer = new UpdateExpressionAnalyzer();
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void nullArgumentsThrowException() {
    VariableExpression varExpr = new VariableExpression(dummyRange, "x");
    UpdateExpression expr = new UpdateExpression(dummyRange, varExpr, UpdateOperator.INCREMENT);
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(expr, null));
  }

  @Test
  void throwsExceptionWhenTargetIsNotAVariable() {
    LiteralExpression literal = new LiteralExpression(dummyRange, 5);
    UpdateExpression expr = new UpdateExpression(dummyRange, literal, UpdateOperator.INCREMENT);
    assertThrows(InvalidUpdateTargetException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenTargetSymbolIsNotFound() {
    VariableExpression varExpr = new VariableExpression(dummyRange, "unknownVar");
    UpdateExpression expr = new UpdateExpression(dummyRange, varExpr, UpdateOperator.INCREMENT);
    assertThrows(InvalidUpdateTargetException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenOperandTypeIsNotNumeric() {
    VariableExpression varExpr = new VariableExpression(dummyRange, "flag");
    context.symbols().define(new Symbol("flag", SymbolKind.VARIABLE, PrimitiveType.BOOLEAN, false));
    UpdateExpression expr = new UpdateExpression(dummyRange, varExpr, UpdateOperator.INCREMENT);
    assertThrows(InvalidUpdateOperandException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithValidIntegerVariableUpdate() {
    VariableExpression varExpr = new VariableExpression(dummyRange, "counter");
    context.symbols().define(new Symbol("counter", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false));
    UpdateExpression expr = new UpdateExpression(dummyRange, varExpr, UpdateOperator.INCREMENT);
    IASTType resultType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.INTEGER, resultType);
  }

  @Test
  void succeedsWithValidDoubleParameterUpdate() {
    VariableExpression varExpr = new VariableExpression(dummyRange, "score");
    context.symbols().define(new Symbol("score", SymbolKind.PARAMETER, PrimitiveType.DOUBLE, false));
    UpdateExpression expr = new UpdateExpression(dummyRange, varExpr, UpdateOperator.DECREMENT);
    IASTType resultType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.DOUBLE, resultType);
  }
}