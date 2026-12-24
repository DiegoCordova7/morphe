package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.DefaultPattern;
import dev.morphe.ast.pattern.OrPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrPatternAnalyzerTest {

  private OrPatternAnalyzer analyzer;
  private SemanticContext context;
  private SemanticPatternVisitor visitor;
  private OrPattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new OrPatternAnalyzer();
    context = new SemanticContext();
    visitor = new SemanticPatternVisitor();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    DefaultPattern alternative = new DefaultPattern(dummyRange);
    dummyPattern = new OrPattern(dummyRange, List.of(alternative));
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, context, null));
  }

  @Test
  void succeedsWhenAnalyzingOrPattern() {
    Void result = analyzer.analyze(dummyPattern, context, visitor);
    assertNull(result);
  }
}