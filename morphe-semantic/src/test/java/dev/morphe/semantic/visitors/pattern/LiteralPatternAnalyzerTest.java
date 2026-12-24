package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.type.IncompatibleTypesException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LiteralPatternAnalyzerTest {

  private LiteralPatternAnalyzer analyzer;
  private SemanticContext context;
  private LiteralPattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new LiteralPatternAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyPattern = new LiteralPattern(dummyRange, 42);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null));
  }

  @Test
  void throwsExceptionWhenTypesAreIncompatible() {
    context.expectedType(PrimitiveType.STRING);
    assertThrows(IncompatibleTypesException.class, () -> analyzer.analyze(dummyPattern, context));
  }

  @Test
  void succeedsWhenTypesAreCompatible() {
    context.expectedType(PrimitiveType.INTEGER);
    Void result = analyzer.analyze(dummyPattern, context);
    assertNull(result);
  }
}