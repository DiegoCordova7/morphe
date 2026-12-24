package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.IfExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleIfBranchesException;
import dev.morphe.semantic.exception.expression.InvalidIfConditionException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IfExpressionAnalyzerTest {

  private IfExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    analyzer = new IfExpressionAnalyzer(visitor);
    context = new SemanticContext();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new IfExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    LiteralExpression condition = new LiteralExpression(dummyRange, true);
    LiteralExpression thenBranch = new LiteralExpression(dummyRange, 1);
    LiteralExpression elseBranch = new LiteralExpression(dummyRange, 2);
    IfExpression ifExpr = new IfExpression(dummyRange, condition, thenBranch, elseBranch);

    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(ifExpr, null));
  }

  @Test
  void throwsExceptionWhenConditionIsNotBoolean() {
    LiteralExpression condition = new LiteralExpression(dummyRange, 42);
    LiteralExpression thenBranch = new LiteralExpression(dummyRange, 1);
    LiteralExpression elseBranch = new LiteralExpression(dummyRange, 2);
    IfExpression ifExpr = new IfExpression(dummyRange, condition, thenBranch, elseBranch);
    assertThrows(InvalidIfConditionException.class, () -> analyzer.analyze(ifExpr, context));
  }

  @Test
  void throwsExceptionWhenBranchesAreIncompatible() {
    LiteralExpression condition = new LiteralExpression(dummyRange, true);
    LiteralExpression thenBranch = new LiteralExpression(dummyRange, 1);
    LiteralExpression elseBranch = new LiteralExpression(dummyRange, "text");
    IfExpression ifExpr = new IfExpression(dummyRange, condition, thenBranch, elseBranch);
    assertThrows(IncompatibleIfBranchesException.class, () -> analyzer.analyze(ifExpr, context));
  }

  @Test
  void succeedsWithValidIfExpression() {
    LiteralExpression condition = new LiteralExpression(dummyRange, true);
    LiteralExpression thenBranch = new LiteralExpression(dummyRange, 10);
    LiteralExpression elseBranch = new LiteralExpression(dummyRange, 20);
    IfExpression ifExpr = new IfExpression(dummyRange, condition, thenBranch, elseBranch);
    IASTType resolvedType = analyzer.analyze(ifExpr, context);
    assertEquals(PrimitiveType.INTEGER, resolvedType);
  }
}