package dev.morphe.semantic.visitors.context;

import dev.morphe.ast.IASTNode;
import dev.morphe.ast.declaration.FunctionDeclaration;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.context.DestructuringSymbolsNotFoundException;
import dev.morphe.semantic.exception.context.ExpressionResultNotFoundException;
import dev.morphe.semantic.exception.context.SymbolNotFoundException;
import dev.morphe.semantic.exception.context.VisitorNotInitializedException;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SemanticContextTest {

  private SemanticContext context;
  private SourceRange dummyRange;
  private IExpression dummyExpression;
  private IASTNode dummyNode;
  private FunctionDeclaration dummyFunction;
  private LambdaExpression dummyLambda;
  private DestructuringStatement dummyDestructuring;

  @BeforeEach
  void setUp() {
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyExpression = new LiteralExpression(dummyRange, 42);
    dummyNode = () -> dummyRange;
    BlockStatement dummyBody = new BlockStatement(dummyRange, List.of());
    dummyFunction = new FunctionDeclaration(dummyRange, "foo", List.of(), PrimitiveType.INTEGER, dummyBody);
    dummyLambda = new LambdaExpression(dummyRange, List.of(), dummyExpression);
    dummyDestructuring = new DestructuringStatement(dummyRange, "c1", List.of(), null);
  }

  @Test
  void initializesCoreComponentsSuccessfully() {
    assertNotNull(context.symbols());
    assertNotNull(context.resolver());
    assertNotNull(context.checker());
    assertNotNull(context.natives());
  }

  @Test
  void managesLexicalScopes() {
    assertNotNull(context.scope());
    context.enterScope(ScopeKind.FUNCTION);
    assertEquals(ScopeKind.FUNCTION, context.scope().kind());
    context.exitScope();
    assertNotNull(context.scope());
  }

  @Test
  void managesExpectedType() {
    assertNull(context.expectedType());
    context.expectedType(PrimitiveType.INTEGER);
    assertEquals(PrimitiveType.INTEGER, context.expectedType());
  }

  @Test
  void managesExpressionResults() {
    ExpressionResult result = new ExpressionResult(PrimitiveType.INTEGER, true);
    assertThrows(NullSemanticArgumentException.class, () -> context.expressionResult(null, result));
    assertThrows(NullSemanticArgumentException.class, () -> context.expressionResult(dummyExpression, null));
    assertThrows(ExpressionResultNotFoundException.class, () -> context.expressionResult(dummyExpression));
    assertThrows(NullSemanticArgumentException.class, () -> context.expressionResult(null));
    context.expressionResult(dummyExpression, result);
    assertEquals(result, context.expressionResult(dummyExpression));
  }

  @Test
  void managesVisitorsWithInitializationChecks() {
    assertThrows(VisitorNotInitializedException.class, () -> context.expressionVisitor());
    assertThrows(VisitorNotInitializedException.class, () -> context.statementVisitor());
    assertThrows(VisitorNotInitializedException.class, () -> context.patternVisitor());
    assertThrows(NullSemanticArgumentException.class, () -> context.expressionVisitor(null));
    assertThrows(NullSemanticArgumentException.class, () -> context.statementVisitor(null));
    assertThrows(NullSemanticArgumentException.class, () -> context.patternVisitor(null));
    SemanticExpressionVisitor expVisitor = new SemanticExpressionVisitor();
    SemanticStatementVisitor stmtVisitor = new SemanticStatementVisitor(expVisitor);
    SemanticPatternVisitor patVisitor = new SemanticPatternVisitor();
    context.expressionVisitor(expVisitor);
    context.statementVisitor(stmtVisitor);
    context.patternVisitor(patVisitor);
    assertEquals(expVisitor, context.expressionVisitor());
    assertEquals(stmtVisitor, context.statementVisitor());
    assertEquals(patVisitor, context.patternVisitor());
  }

  @Test
  void managesNodeSymbols() {
    Symbol symbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    assertThrows(NullSemanticArgumentException.class, () -> context.symbol(null, symbol));
    assertThrows(NullSemanticArgumentException.class, () -> context.symbol(dummyNode, null));
    assertThrows(SymbolNotFoundException.class, () -> context.symbol(dummyNode));
    assertThrows(NullSemanticArgumentException.class, () -> context.symbol(null));
    context.symbol(dummyNode, symbol);
    assertEquals(symbol, context.symbol(dummyNode));
  }

  @Test
  void managesFunctionAndLambdaParameters() {
    List<Symbol> paramList = List.of(new Symbol("a", SymbolKind.PARAMETER, PrimitiveType.INTEGER, false));
    assertNull(context.parameterSymbols(dummyFunction));
    context.parameterSymbols(dummyFunction, paramList);
    assertEquals(paramList, context.parameterSymbols(dummyFunction));
    assertNull(context.parameterSymbols(dummyLambda));
    context.parameterSymbols(dummyLambda, paramList);
    assertEquals(paramList, context.parameterSymbols(dummyLambda));
  }

  @Test
  void managesDestructuringSymbols() {
    List<Symbol> destList = List.of(new Symbol("b", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false));
    assertThrows(NullSemanticArgumentException.class, () -> context.destructuringSymbols(null, destList));
    assertThrows(NullSemanticArgumentException.class, () -> context.destructuringSymbols(dummyDestructuring, null));
    assertThrows(DestructuringSymbolsNotFoundException.class, () -> context.destructuringSymbols(dummyDestructuring));
    assertThrows(NullSemanticArgumentException.class, () -> context.destructuringSymbols(null));
    context.destructuringSymbols(dummyDestructuring, destList);
    assertEquals(destList, context.destructuringSymbols(dummyDestructuring));
  }
}