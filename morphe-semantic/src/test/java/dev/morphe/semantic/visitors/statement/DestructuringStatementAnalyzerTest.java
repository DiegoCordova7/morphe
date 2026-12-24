package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.type.UnknownTypeException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DestructuringStatementAnalyzerTest {

  private DestructuringStatementAnalyzer analyzer;
  private SemanticContext context;
  private DestructuringStatement dummyStatement;

  @BeforeEach
  void setUp() {
    analyzer = new DestructuringStatementAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(
        new SourcePosition(1, 1, 1),
        new SourcePosition(1, 1, 2)
    );
    dummyStatement = new DestructuringStatement(
        dummyRange,
        "UnknownType",
        List.of(),
        new LiteralExpression(dummyRange, "5")
    );
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyStatement, null));
  }

  @Test
  void unknownTypeThrowsException() {
    assertThrows(UnknownTypeException.class, () -> analyzer.analyze(dummyStatement, context));
  }
}