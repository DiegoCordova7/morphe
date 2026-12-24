package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.ArrayPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.UnsupportedPatternTypeException;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayPatternAnalyzerTest {

  private ArrayPatternAnalyzer analyzer;
  private SemanticContext context;
  private SemanticPatternVisitor visitor;
  private ArrayPattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new ArrayPatternAnalyzer();
    context = new SemanticContext();
    visitor = new SemanticPatternVisitor();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyPattern = new ArrayPattern(dummyRange, List.of(), null);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, context, null));
  }

  @Test
  void unsupportedPatternTypeThrowsExceptionWhenExpectedTypeNotArray() {
    context.expectedType(PrimitiveType.INTEGER);
    assertThrows(UnsupportedPatternTypeException.class, () -> analyzer.analyze(dummyPattern, context, visitor));
  }
}