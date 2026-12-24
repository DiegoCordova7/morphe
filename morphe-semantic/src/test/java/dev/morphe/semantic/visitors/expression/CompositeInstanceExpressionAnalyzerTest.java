package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.CompositeInstanceExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.*;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositeInstanceExpressionAnalyzerTest {

  private CompositeInstanceExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;
  private CompositeType pointType;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new CompositeInstanceExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    pointType = new CompositeType("Point", List.of(
        new CompositeType.CompositeField("x", PrimitiveType.INTEGER),
        new CompositeType.CompositeField("y", PrimitiveType.INTEGER)
    ));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new CompositeInstanceExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", List.of());
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(expr, null));
  }

  @Test
  void throwsExceptionWhenTypeIsUndefined() {
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "NonExistent", List.of());
    assertThrows(UndefinedTypeException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenSymbolIsNotCompositeType() {
    context.symbols().define(new Symbol("NotAType", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false));
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "NotAType", List.of());
    assertThrows(InvalidCompositeInstanceException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenFieldIsNotFound() {
    context.symbols().define(new Symbol("Point", SymbolKind.TYPE, pointType, false));
    List<CompositeInstanceExpression.FieldInitializer> initializers = List.of(
        new CompositeInstanceExpression.FieldInitializer("unknown", new LiteralExpression(dummyRange, 1))
    );
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", initializers);
    assertThrows(FieldNotFoundException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenFieldIsDuplicated() {
    context.symbols().define(new Symbol("Point", SymbolKind.TYPE, pointType, false));
    List<CompositeInstanceExpression.FieldInitializer> initializers = List.of(
        new CompositeInstanceExpression.FieldInitializer("x", new LiteralExpression(dummyRange, 1)),
        new CompositeInstanceExpression.FieldInitializer("x", new LiteralExpression(dummyRange, 2))
    );
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", initializers);
    assertThrows(DuplicateFieldInitializerException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenInitializerValueIsIncompatible() {
    context.symbols().define(new Symbol("Point", SymbolKind.TYPE, pointType, false));
    List<CompositeInstanceExpression.FieldInitializer> initializers = List.of(
        new CompositeInstanceExpression.FieldInitializer("x", new LiteralExpression(dummyRange, "string_val")),
        new CompositeInstanceExpression.FieldInitializer("y", new LiteralExpression(dummyRange, 2))
    );
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", initializers);
    assertThrows(IncompatibleFieldInitializerException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void throwsExceptionWhenFieldIsMissing() {
    context.symbols().define(new Symbol("Point", SymbolKind.TYPE, pointType, false));
    List<CompositeInstanceExpression.FieldInitializer> initializers = List.of(
        new CompositeInstanceExpression.FieldInitializer("x", new LiteralExpression(dummyRange, 1))
    );
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", initializers);
    assertThrows(MissingFieldInitializerException.class, () -> analyzer.analyze(expr, context));
  }

  @Test
  void succeedsWithValidCompositeInstance() {
    context.symbols().define(new Symbol("Point", SymbolKind.TYPE, pointType, false));
    List<CompositeInstanceExpression.FieldInitializer> initializers = List.of(
        new CompositeInstanceExpression.FieldInitializer("x", new LiteralExpression(dummyRange, 1)),
        new CompositeInstanceExpression.FieldInitializer("y", new LiteralExpression(dummyRange, 2))
    );
    CompositeInstanceExpression expr = new CompositeInstanceExpression(dummyRange, "Point", initializers);
    CompositeType resolvedType = analyzer.analyze(expr, context);
    assertEquals(pointType, resolvedType);
  }
}