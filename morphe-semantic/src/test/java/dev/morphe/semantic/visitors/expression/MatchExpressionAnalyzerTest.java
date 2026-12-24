package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.MatchExpression;
import dev.morphe.ast.pattern.DefaultPattern;
import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleMatchResultException;
import dev.morphe.semantic.exception.expression.MissingDefaultCaseException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchExpressionAnalyzerTest {

  private MatchExpressionAnalyzer analyzer;
  private SemanticContext context;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    SemanticExpressionVisitor exprVisitor = new SemanticExpressionVisitor();
    SemanticPatternVisitor patternVisitor = new SemanticPatternVisitor();
    analyzer = new MatchExpressionAnalyzer(exprVisitor);
    context = new SemanticContext();
    context.expressionVisitor(exprVisitor);
    context.patternVisitor(patternVisitor);
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2)
);
  }

  @Test
  void constructorThrowsExceptionWhenVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new MatchExpressionAnalyzer(null));
  }

  @Test
  void nullArgumentsThrowException() {
    MatchExpression matchExpr = new MatchExpression(
        dummyRange, new LiteralExpression(dummyRange, 1),
        List.of(new MatchExpression.MatchCase(new DefaultPattern(dummyRange), new LiteralExpression(dummyRange, 0)))
    );
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(matchExpr, null));
  }

  @Test
  void throwsExceptionWhenMissingDefaultCase() {
    MatchExpression matchExpr = new MatchExpression(
        dummyRange, new LiteralExpression(dummyRange, 1),
        List.of(new MatchExpression.MatchCase(new LiteralPattern(dummyRange, 1), new LiteralExpression(dummyRange, 10)))
    );

    assertThrows(MissingDefaultCaseException.class, () -> analyzer.analyze(matchExpr, context));
  }

  @Test
  void throwsExceptionWhenCaseResultsAreIncompatible() {
    MatchExpression matchExpr = new MatchExpression(
        dummyRange, new LiteralExpression(dummyRange, 1),
        List.of(
            new MatchExpression.MatchCase(new LiteralPattern(dummyRange, 1), new LiteralExpression(dummyRange, 10)),
            new MatchExpression.MatchCase(new DefaultPattern(dummyRange), new LiteralExpression(dummyRange, "incompatible"))
        )
    );
    assertThrows(IncompatibleMatchResultException.class, () -> analyzer.analyze(matchExpr, context));
  }

  @Test
  void succeedsWithValidMatchExpression() {
    MatchExpression matchExpr = new MatchExpression(
        dummyRange, new LiteralExpression(dummyRange, 1),
        List.of(
            new MatchExpression.MatchCase(new LiteralPattern(dummyRange, 1), new LiteralExpression(dummyRange, 10)),
            new MatchExpression.MatchCase(new DefaultPattern(dummyRange), new LiteralExpression(dummyRange, 20))
        )
    );
    IASTType resultType = analyzer.analyze(matchExpr, context);
    assertEquals(PrimitiveType.INTEGER, resultType);
  }
}