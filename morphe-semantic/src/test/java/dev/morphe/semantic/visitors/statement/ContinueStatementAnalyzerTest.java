package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.ContinueStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.InvalidContinueContextException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContinueStatementAnalyzerTest {

  private ContinueStatementAnalyzer analyzer;
  private SemanticContext context;
  private ContinueStatement continueStatement;

  @BeforeEach
  void setUp() {
    analyzer = new ContinueStatementAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    continueStatement = new ContinueStatement(dummyRange);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(continueStatement, null));
  }

  @Test
  void throwsExceptionWhenOutsideLoop() {
    assertThrows(InvalidContinueContextException.class, () -> analyzer.analyze(continueStatement, context));
  }

  @Test
  void succeedsWhenInsideLoopScope() {
    context.enterScope(ScopeKind.LOOP);
    try {
      StatementResult result = analyzer.analyze(continueStatement, context);
      assertNotNull(result);
      assertFalse(result.alwaysReturns());
    } finally {
      context.exitScope();
    }
  }
}