package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.FunctionCallExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArgumentCountException;
import dev.morphe.semantic.exception.expression.InvalidFunctionCallException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FunctionCallExpressionAnalyzerTest {

  private FunctionCallExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new FunctionCallExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new FunctionCallExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    VariableExpression funcExpr = new VariableExpression(dummyRange, "foo");
    FunctionCallExpression callExpr = new FunctionCallExpression(dummyRange, funcExpr, List.of());
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(callExpr, null));
  }

  @Test
  void throwsExceptionWhenTargetIsNotAFunction() {
    VariableExpression funcExpr = new VariableExpression(dummyRange, "notFunc");
    context.symbols().define(new Symbol("notFunc", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false));
    FunctionCallExpression callExpr = new FunctionCallExpression(dummyRange, funcExpr, List.of());
    assertThrows(InvalidFunctionCallException.class, () -> analyzer.analyze(callExpr, context));
  }

  @Test
  void throwsExceptionWhenArgumentCountMismatches() {
    FunctionType funcType = new FunctionType(List.of(PrimitiveType.INTEGER), PrimitiveType.BOOLEAN);
    VariableExpression funcExpr = new VariableExpression(dummyRange, "check");
    context.symbols().define(new Symbol("check", SymbolKind.FUNCTION, funcType, false));
    FunctionCallExpression callExpr = new FunctionCallExpression(dummyRange, funcExpr, List.of());
    assertThrows(InvalidArgumentCountException.class, () -> analyzer.analyze(callExpr, context));
  }

  @Test
  void throwsExceptionWhenArgumentTypeIsIncompatible() {
    FunctionType funcType = new FunctionType(List.of(PrimitiveType.INTEGER), PrimitiveType.BOOLEAN);
    VariableExpression funcExpr = new VariableExpression(dummyRange, "check");
    context.symbols().define(new Symbol("check", SymbolKind.FUNCTION, funcType, false));
    FunctionCallExpression callExpr = new FunctionCallExpression(
        dummyRange, funcExpr, List.of(new LiteralExpression(dummyRange, "string_arg"))
    );
    assertThrows(IncompatibleArgumentException.class, () -> analyzer.analyze(callExpr, context));
  }

  @Test
  void succeedsWithValidFunctionCall() {
    FunctionType funcType = new FunctionType(List.of(PrimitiveType.INTEGER), PrimitiveType.BOOLEAN);
    VariableExpression funcExpr = new VariableExpression(dummyRange, "check");
    context.symbols().define(new Symbol("check", SymbolKind.FUNCTION, funcType, false));
    FunctionCallExpression callExpr = new FunctionCallExpression(
        dummyRange, funcExpr, List.of(new LiteralExpression(dummyRange, 42))
    );
    IASTType returnType = analyzer.analyze(callExpr, context);
    assertEquals(PrimitiveType.BOOLEAN, returnType);
  }
}