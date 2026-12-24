package dev.morphe.compiler.context;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.compiler.exception.context.*;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class CompilerFunctionContextTest {

  private CompilerContext compilerContext;
  private CompilerFunctionContext functionContext;

  @BeforeEach
  void setUp() {
    BytecodeBuilder builder = new BytecodeBuilder();
    SemanticContext semanticContext = new SemanticContext();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    compilerContext = new CompilerContext(builder, semanticContext, nativeInstructions);
    functionContext = new CompilerFunctionContext(compilerContext, null);
  }

  @Test
  void shouldRejectNullCompilerContext() {
    assertThrows(NullCompilerContextException.class, () -> new CompilerFunctionContext(null, null));
  }

  @Test
  void shouldExposeCompilerAndParent() {
    assertEquals(compilerContext, functionContext.compiler());
    assertNull(functionContext.parent());
    CompilerFunctionContext childContext = new CompilerFunctionContext(compilerContext, functionContext);
    assertEquals(functionContext, childContext.parent());
  }

  @Test
  void shouldAllocateAndRetrieveSlots() {
    Symbol symbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    assertEquals(0, functionContext.slotCount());
    assertFalse(functionContext.hasSlot(symbol));
    int assignedSlot = functionContext.allocateSlot(symbol);
    assertEquals(0, assignedSlot);
    assertTrue(functionContext.hasSlot(symbol));
    assertEquals(0, functionContext.slot(symbol));
    assertEquals(1, functionContext.slotCount());
  }

  @Test
  void shouldRejectNullSymbolOnSlotOperations() {
    assertThrows(NullSymbolException.class, () -> functionContext.allocateSlot(null));
    assertThrows(NullSymbolException.class, () -> functionContext.slot(null));
    assertThrows(NullSymbolException.class, () -> functionContext.hasSlot(null));
  }

  @Test
  void shouldRejectDuplicateSlotAllocation() {
    Symbol symbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    functionContext.allocateSlot(symbol);
    assertThrows(DuplicateSlotException.class, () -> functionContext.allocateSlot(symbol));
  }

  @Test
  void shouldThrowWhenSlotNotFound() {
    Symbol symbol = new Symbol("missing", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    assertThrows(SlotNotFoundException.class, () -> functionContext.slot(symbol));
  }

  @Test
  void shouldAllocateTemporarySlots() {
    assertEquals(0, functionContext.slotCount());
    int temp1 = functionContext.allocateTemporarySlot();
    int temp2 = functionContext.allocateTemporarySlot();
    assertEquals(0, temp1);
    assertEquals(1, temp2);
    assertEquals(2, functionContext.slotCount());
  }

  @Test
  void shouldCaptureSymbolFromParentLocalSlot() {
    Symbol symbol = new Symbol("outerVar", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    functionContext.allocateSlot(symbol);
    CompilerFunctionContext childContext = new CompilerFunctionContext(compilerContext, functionContext);
    assertEquals(0, childContext.captureCount());
    int captureIndex = childContext.capture(symbol);
    assertEquals(0, captureIndex);
    assertEquals(1, childContext.captureCount());
    assertEquals(1, childContext.captures().size());
    assertEquals(0, childContext.capture(symbol));
  }

  @Test
  void shouldCaptureSymbolRecursivelyFromParentCapture() {
    Symbol symbol = new Symbol("deepVar", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    functionContext.allocateSlot(symbol);
    CompilerFunctionContext middleContext = new CompilerFunctionContext(compilerContext, functionContext);
    CompilerFunctionContext innerContext = new CompilerFunctionContext(compilerContext, middleContext);
    int middleCapture = middleContext.capture(symbol);
    int innerCapture = innerContext.capture(symbol);
    assertEquals(0, middleCapture);
    assertEquals(0, innerCapture);
    assertEquals(1, innerContext.captureCount());
  }

  @Test
  void shouldRejectCaptureWhenSymbolNotAvailable() {
    Symbol symbol = new Symbol("unreachable", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    CompilerFunctionContext childContext = new CompilerFunctionContext(compilerContext, functionContext);
    assertThrows(SymbolNotAvailableException.class, () -> childContext.capture(symbol));
  }

  @Test
  void shouldRejectNullSymbolOnCapture() {
    assertThrows(NullSymbolException.class, () -> functionContext.capture(null));
  }

  @Test
  void shouldManageLoopLabels() {
    Label breakLabel = new Label();
    Label continueLabel = new Label();
    assertThrows(NotInLoopException.class, () -> functionContext.breakLabel());
    assertThrows(NotInLoopException.class, () -> functionContext.continueLabel());
    assertThrows(NotInLoopException.class, () -> functionContext.exitLoop());
    functionContext.enterLoop(breakLabel, continueLabel);
    assertEquals(breakLabel, functionContext.breakLabel());
    assertEquals(continueLabel, functionContext.continueLabel());
    functionContext.exitLoop();
    assertThrows(NotInLoopException.class, () -> functionContext.breakLabel());
  }

  @Test
  void shouldRejectNullLabelsOnEnterLoop() {
    Label label = new Label();
    assertThrows(NullLabelException.class, () -> functionContext.enterLoop(null, label));
    assertThrows(NullLabelException.class, () -> functionContext.enterLoop(label, null));
  }
}