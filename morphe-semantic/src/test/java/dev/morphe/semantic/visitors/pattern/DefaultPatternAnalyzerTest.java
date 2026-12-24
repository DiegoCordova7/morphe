package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.DefaultPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DefaultPatternAnalyzerTest {

  private DefaultPatternAnalyzer analyzer;
  private SemanticContext context;
  private DefaultPattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new DefaultPatternAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyPattern = new DefaultPattern(dummyRange);
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null));
  }

  @Test
  void succeedsWhenAnalyzingDefaultPattern() {
    Void result = analyzer.analyze(dummyPattern, context);
    assertNull(result);
  }
}