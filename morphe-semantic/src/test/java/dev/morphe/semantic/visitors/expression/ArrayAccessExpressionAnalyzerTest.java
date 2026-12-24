package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.ArrayAccessExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.ArrayType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArrayAccessException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayAccessExpressionAnalyzerTest {

  private SemanticExpressionVisitor visitor;
  private ArrayAccessExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    visitor = new SemanticExpressionVisitor();
    analyzer = new ArrayAccessExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new ArrayAccessExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    VariableExpression arrayExpr = new VariableExpression(dummyRange, "arr");
    LiteralExpression indexExpr = new LiteralExpression(dummyRange, 0);
    ArrayAccessExpression accessExpr = new ArrayAccessExpression(dummyRange, arrayExpr, indexExpr);
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(accessExpr, null));
  }

  @Test
  void throwsExceptionWhenExpressionIsNotAnArray() {
    LiteralExpression arrayExpr = new LiteralExpression(dummyRange, 42);
    LiteralExpression indexExpr = new LiteralExpression(dummyRange, 0);
    ArrayAccessExpression accessExpr = new ArrayAccessExpression(dummyRange, arrayExpr, indexExpr);
    assertThrows(InvalidArrayAccessException.class, () -> analyzer.analyze(accessExpr, context));
  }

  @Test
  void throwsExceptionWhenIndexIsNotAnInteger() {
    Symbol arraySymbol = new Symbol("arr", SymbolKind.VARIABLE, new ArrayType(PrimitiveType.INTEGER), false);
    context.symbols().define(arraySymbol);
    VariableExpression arrayExpr = new VariableExpression(dummyRange, "arr");
    LiteralExpression indexExpr = new LiteralExpression(dummyRange, "invalid_index");
    ArrayAccessExpression accessExpr = new ArrayAccessExpression(dummyRange, arrayExpr, indexExpr);
    assertThrows(InvalidArrayAccessException.class, () -> analyzer.analyze(accessExpr, context));
  }

  @Test
  void succeedsWithValidArrayAccess() {
    Symbol arraySymbol = new Symbol("arr", SymbolKind.VARIABLE, new ArrayType(PrimitiveType.INTEGER), false);
    context.symbols().define(arraySymbol);
    VariableExpression arrayExpr = new VariableExpression(dummyRange, "arr");
    LiteralExpression indexExpr = new LiteralExpression(dummyRange, 0);
    ArrayAccessExpression accessExpr = new ArrayAccessExpression(dummyRange, arrayExpr, indexExpr);
    IASTType elementType = analyzer.analyze(accessExpr, context);
    assertEquals(PrimitiveType.INTEGER, elementType);
  }
}