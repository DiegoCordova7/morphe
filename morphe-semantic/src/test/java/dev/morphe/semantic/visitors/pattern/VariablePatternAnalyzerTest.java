package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.IncompatiblePatternVariableTypeException;
import dev.morphe.semantic.exception.pattern.InvalidPatternVariableException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariablePatternAnalyzerTest {

  private VariablePatternAnalyzer analyzer;
  private SemanticContext context;
  private VariablePattern dummyPattern;

  @BeforeEach
  void setUp() {
    analyzer = new VariablePatternAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyPattern = new VariablePattern(dummyRange, "x");
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyPattern, null));
  }

  @Test
  void throwsExceptionWhenSymbolNotFoundOrNotVariable() {
    context.expectedType(PrimitiveType.INTEGER);
    assertThrows(InvalidPatternVariableException.class, () -> analyzer.analyze(dummyPattern, context));
  }

  @Test
  void throwsExceptionWhenVariableTypeIsMismatched() {
    context.expectedType(PrimitiveType.INTEGER);
    Symbol stringSymbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.STRING, false);
    context.symbols().define(stringSymbol);
    assertThrows(IncompatiblePatternVariableTypeException.class, () -> analyzer.analyze(dummyPattern, context));
  }

  @Test
  void succeedsWhenVariableMatchesExpectedType() {
    context.expectedType(PrimitiveType.INTEGER);
    Symbol intSymbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    context.symbols().define(intSymbol);
    Void result = analyzer.analyze(dummyPattern, context);
    assertNull(result);
  }
}