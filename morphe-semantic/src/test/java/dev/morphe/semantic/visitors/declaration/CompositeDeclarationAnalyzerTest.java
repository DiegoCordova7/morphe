package dev.morphe.semantic.visitors.declaration;

import dev.morphe.ast.declaration.CompositeDeclaration;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.TraitType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositeDeclarationAnalyzerTest {

  private CompositeDeclarationAnalyzer analyzer;
  private SemanticContext context;
  private CompositeDeclaration dummyDeclaration;

  @BeforeEach
  void setUp() {
    analyzer = new CompositeDeclarationAnalyzer();
    context = new SemanticContext();
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    dummyDeclaration = new CompositeDeclaration(dummyRange, "Point", List.of());
  }

  @Test
  void nullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(dummyDeclaration, null));
  }

  @Test
  void succeedsWhenAnalyzingCompositeDeclaration() {
    Void result = analyzer.analyze(dummyDeclaration, context);
    assertNull(result);
    assertNotNull(context.symbols().resolve("Point"));
  }

  @Test
  void shouldAnalyzeCompositeDeclarationWithTraits() {
    SourceRange dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    TraitType namedTrait = new TraitType("Named", List.of());
    Symbol traitSymbol = new Symbol("Named", SymbolKind.TYPE, namedTrait, false);
    context.symbols().define(traitSymbol);
    CompositeDeclaration declarationWithTraits = new CompositeDeclaration(
        dummyRange, "User", List.of(namedTrait), List.of()
    );
    Void result = analyzer.analyze(declarationWithTraits, context);
    assertNull(result);
    Symbol symbol = context.symbols().resolve("User");
    assertNotNull(symbol);
    assertInstanceOf(CompositeType.class, symbol.type());
    CompositeType compositeType = (CompositeType) symbol.type();
    assertEquals("User", compositeType.name());
    assertEquals(1, compositeType.traits().size());
  }
}