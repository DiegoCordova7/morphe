package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.pattern.RangePattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.InvalidRangeException;
import dev.morphe.semantic.exception.pattern.UnsupportedRangeTypeException;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RangePatternAnalyzerTest {

  private RangePatternAnalyzer analyzer;
  private SemanticContext context;
  private SemanticPatternVisitor visitor;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    analyzer = new RangePatternAnalyzer();
    context = new SemanticContext();
    visitor = new SemanticPatternVisitor();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void nullArgumentsThrowException() {
    RangePattern pattern = new RangePattern(dummyRange, new LiteralPattern(dummyRange, 1), new LiteralPattern(dummyRange, 5));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(pattern, null, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(pattern, context, null));
  }

  @Test
  void unsupportedRangeTypeThrowsException() {
    context.expectedType(PrimitiveType.STRING);
    RangePattern pattern = new RangePattern(dummyRange, new LiteralPattern(dummyRange, 1), new LiteralPattern(dummyRange, 5));
    assertThrows(UnsupportedRangeTypeException.class, () -> analyzer.analyze(pattern, context, visitor));
  }

  @Test
  void invalidRangeBoundsThrowsException() {
    context.expectedType(PrimitiveType.INTEGER);
    RangePattern pattern = new RangePattern(dummyRange, new LiteralPattern(dummyRange, 10), new LiteralPattern(dummyRange, 5));
    assertThrows(InvalidRangeException.class, () -> analyzer.analyze(pattern, context, visitor));
  }

  @Test
  void succeedsWithValidIntegerRange() {
    context.expectedType(PrimitiveType.INTEGER);
    RangePattern pattern = new RangePattern(dummyRange, new LiteralPattern(dummyRange, 1), new LiteralPattern(dummyRange, 10));
    Void result = analyzer.analyze(pattern, context, visitor);
    assertNull(result);
  }
}