package dev.morphe.compiler.context;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.compiler.exception.context.NegativeSubjectSlotException;
import dev.morphe.compiler.exception.context.NullFunctionContextException;
import dev.morphe.compiler.exception.context.NullLabelException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompilerPatternContextTest {

  private CompilerFunctionContext functionContext;
  private Label matchedLabel;
  private Label failedLabel;

  @BeforeEach
  void setUp() {
    BytecodeBuilder builder = new BytecodeBuilder();
    SemanticContext semanticContext = new SemanticContext();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    CompilerContext compilerContext = new CompilerContext(builder, semanticContext, nativeInstructions);
    functionContext = new CompilerFunctionContext(compilerContext, null);
    matchedLabel = new Label();
    failedLabel = new Label();
  }

  @Test
  void shouldCreateValidPatternContextAndExposeGetters() {
    CompilerPatternContext patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    assertEquals(functionContext, patternContext.function());
    assertEquals(0, patternContext.subjectSlot());
    assertEquals(matchedLabel, patternContext.matched());
    assertEquals(failedLabel, patternContext.failed());
  }

  @Test
  void shouldRejectNullFunctionContext() {
    assertThrows(NullFunctionContextException.class, () -> new CompilerPatternContext(null, 0, matchedLabel, failedLabel));
  }

  @Test
  void shouldRejectNegativeSubjectSlot() {
    assertThrows(NegativeSubjectSlotException.class, () -> new CompilerPatternContext(functionContext, -1, matchedLabel, failedLabel));
  }

  @Test
  void shouldRejectNullMatchedLabel() {
    assertThrows(NullLabelException.class, () -> new CompilerPatternContext(functionContext, 0, null, failedLabel));
  }

  @Test
  void shouldRejectNullFailedLabel() {
    assertThrows(NullLabelException.class, () -> new CompilerPatternContext(functionContext, 0, matchedLabel, null));
  }

  @Test
  void shouldDelegateSlotOperations() {
    CompilerPatternContext patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    Symbol symbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    int slotIndex = patternContext.allocateSlot(symbol);
    assertEquals(0, slotIndex);
    assertEquals(0, patternContext.slot(symbol));
  }

  @Test
  void shouldDelegateCapture() {
    Symbol outerSymbol = new Symbol("outer", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    functionContext.allocateSlot(outerSymbol);
    CompilerFunctionContext childFunction = new CompilerFunctionContext(functionContext.compiler(), functionContext);
    CompilerPatternContext patternContext = new CompilerPatternContext(childFunction, 0, matchedLabel, failedLabel);
    int captureIndex = patternContext.capture(outerSymbol);
    assertEquals(0, captureIndex);
  }
}