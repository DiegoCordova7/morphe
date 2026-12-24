package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.ArrayLiteralExpression;
import dev.morphe.ast.expression.FieldAccessExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.*;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.FieldNotFoundException;
import dev.morphe.semantic.exception.expression.InvalidFieldAccessException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FieldAccessExpressionAnalyzerTest {

  private FieldAccessExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new FieldAccessExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new FieldAccessExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, new LiteralExpression(dummyRange, 1), "field");
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(expr, null));
  }

  @Test
  void succeedsWithArrayLengthProperty() {
    context.expectedType(new ArrayType(PrimitiveType.INTEGER));
    ArrayLiteralExpression arrayExpr = new ArrayLiteralExpression(dummyRange, List.of(new LiteralExpression(dummyRange, 1)));
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, arrayExpr, "length");
    IASTType fieldType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.INTEGER, fieldType);
  }

  @Test
  void throwsExceptionWhenAccessingInvalidArrayProperty() {
    context.expectedType(new ArrayType(PrimitiveType.INTEGER));
    ArrayLiteralExpression arrayExpr = new ArrayLiteralExpression(dummyRange, List.of(new LiteralExpression(dummyRange, 1)));
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, arrayExpr, "invalid");
    assertThrows(InvalidFieldAccessException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenTargetIsNotCompositeOrArray() {
    LiteralExpression target = new LiteralExpression(dummyRange, 42);
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, target, "field");
    assertThrows(InvalidFieldAccessException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithNamedCompositeTypeFieldAccess() {
    CompositeType pointType = new CompositeType("Point", List.of(
        new CompositeType.CompositeField("x", PrimitiveType.INTEGER)
    ));
    context.symbols().define(new Symbol("pt", SymbolKind.VARIABLE, pointType, false));
    VariableExpression target = new VariableExpression(dummyRange, "pt");
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, target, "x");
    IASTType fieldType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.INTEGER, fieldType);
  }

  @Test
  void throwsExceptionWhenFieldIsNotFoundInNamedComposite() {
    CompositeType pointType = new CompositeType("Point", List.of(
        new CompositeType.CompositeField("x", PrimitiveType.INTEGER)
    ));
    context.symbols().define(new Symbol("pt", SymbolKind.VARIABLE, pointType, false));
    VariableExpression target = new VariableExpression(dummyRange, "pt");
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, target, "y");
    assertThrows(FieldNotFoundException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithAnonymousCompositeTypeFieldAccess() {
    AnonymousCompositeType anonType = new AnonymousCompositeType(List.of(
        new CompositeType.CompositeField("value", PrimitiveType.STRING)
    ));
    context.symbols().define(new Symbol("anon", SymbolKind.VARIABLE, anonType, false));
    VariableExpression target = new VariableExpression(dummyRange, "anon");
    FieldAccessExpression expr = new FieldAccessExpression(dummyRange, target, "value");
    IASTType fieldType = analyzer.analyze(expr, context);
    assertEquals(PrimitiveType.STRING, fieldType);
  }
}