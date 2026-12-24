package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BreakStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.InvalidBreakContextException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BreakStatementAnalyzerTest {

  private BreakStatementAnalyzer analyzer;
  private SemanticContext context;
  private BreakStatement breakStatement;

  @BeforeEach
  void setUp() {
    analyzer = new BreakStatementAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(
        new SourcePosition(1, 1, 1),
        new SourcePosition(1, 1, 2)
    );
    breakStatement = new BreakStatement(dummyRange);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(breakStatement, null));
  }

  @Test
  void throwsExceptionWhenOutsideLoop() {
    assertThrows(InvalidBreakContextException.class, () -> analyzer.analyze(breakStatement, context));
  }

  @Test
  void succeedsWhenInsideLoopScope() {
    context.enterScope(ScopeKind.LOOP);
    try {
      StatementResult result = analyzer.analyze(breakStatement, context);
      assertNotNull(result);
      assertFalse(result.alwaysReturns());
    } finally {
      context.exitScope();
    }
  }
}