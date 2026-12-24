package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.symbol.InvalidSymbolKindException;
import dev.morphe.semantic.exception.symbol.UnknownSymbolException;
import dev.morphe.semantic.result.VariableResult;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariableExpressionAnalyzerTest {

  private VariableExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    analyzer = new VariableExpressionAnalyzer();
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void nullArgumentsThrowException() {
    VariableExpression expr = new VariableExpression(dummyRange, "x");
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(expr, null));
  }

  @Test
  void throwsExceptionWhenSymbolIsUnknown() {
    VariableExpression expr = new VariableExpression(dummyRange, "nonExistent");
    assertThrows(UnknownSymbolException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenSymbolKindIsInvalid() {
    context.symbols().define(new Symbol("MyType", SymbolKind.TYPE, PrimitiveType.INTEGER, false));
    VariableExpression expr = new VariableExpression(dummyRange, "MyType");
    assertThrows(InvalidSymbolKindException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithVariableSymbol() {
    context.symbols().define(new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false));
    VariableExpression expr = new VariableExpression(dummyRange, "x");
    VariableResult result = analyzer.analyze(expr, context);
    assertNotNull(result);
    assertEquals(PrimitiveType.INTEGER, result.type());
    assertEquals(SymbolKind.VARIABLE, result.kind());
  }

  @Test
  void succeedsWithConstantSymbol() {
    context.symbols().define(new Symbol("PI", SymbolKind.CONSTANT, PrimitiveType.DOUBLE, true));
    VariableExpression expr = new VariableExpression(dummyRange, "PI");
    VariableResult result = analyzer.analyze(expr, context);
    assertNotNull(result);
    assertEquals(PrimitiveType.DOUBLE, result.type());
    assertEquals(SymbolKind.CONSTANT, result.kind());
  }

  @Test
  void succeedsWithParameterSymbol() {
    context.symbols().define(new Symbol("param", SymbolKind.PARAMETER, PrimitiveType.BOOLEAN, false));
    VariableExpression expr = new VariableExpression(dummyRange, "param");
    VariableResult result = analyzer.analyze(expr, context);
    assertNotNull(result);
    assertEquals(PrimitiveType.BOOLEAN, result.type());
    assertEquals(SymbolKind.PARAMETER, result.kind());
  }

  @Test
  void succeedsWithFunctionSymbol() {
    context.symbols().define(new Symbol("func", SymbolKind.FUNCTION, PrimitiveType.INTEGER, false));
    VariableExpression expr = new VariableExpression(dummyRange, "func");
    VariableResult result = analyzer.analyze(expr, context);
    assertNotNull(result);
    assertEquals(PrimitiveType.INTEGER, result.type());
    assertEquals(SymbolKind.FUNCTION, result.kind());
  }
}