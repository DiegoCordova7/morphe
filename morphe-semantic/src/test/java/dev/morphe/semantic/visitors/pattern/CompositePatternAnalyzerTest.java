package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.CompositePattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositePatternAnalyzerTest {

  private CompositePatternAnalyzer analyzer;
  private SemanticContext context;
  private SemanticPatternVisitor visitor;
  private CompositePattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new CompositePatternAnalyzer();
    context = new SemanticContext();
    visitor = new SemanticPatternVisitor();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyPattern = new CompositePattern(dummyRange, "Point", List.of());
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, context, null));
  }
}