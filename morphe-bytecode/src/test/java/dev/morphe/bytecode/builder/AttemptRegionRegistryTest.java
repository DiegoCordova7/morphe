package dev.morphe.bytecode.builder;

import dev.morphe.bytecode.exception.argument.InvalidArgumentException;
import dev.morphe.bytecode.exception.argument.NullArgumentException;
import dev.morphe.bytecode.program.AttemptRegion;
import dev.morphe.bytecode.program.BytecodeErrorKind;
import dev.morphe.bytecode.program.ErrorHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttemptRegionRegistryTest {

  private AttemptRegionRegistry registry;

  @BeforeEach
  void setUp() {
    registry = new AttemptRegionRegistry();
  }

  @Test
  void testReserveAndCompleteSuccessfully() {
    Label start = new Label();
    Label end = new Label();
    Label fallback = new Label();
    Label handlerLabel = new Label();
    int index = registry.reserve(start, end, fallback);
    assertTrue(registry.hasPendingRegions());
    registry.addErrorHandler(index, BytecodeErrorKind.DIVISION_BY_ZERO, handlerLabel);
    start.mark(10);
    end.mark(20);
    fallback.mark(25);
    handlerLabel.mark(15);
    registry.complete(index);
    assertFalse(registry.hasPendingRegions());
    List<AttemptRegion> regions = registry.regions();
    assertEquals(1, regions.size());
    AttemptRegion region = regions.get(0);
    assertEquals(10, region.start());
    assertEquals(20, region.end());
    assertEquals(25, region.fallback());
    List<ErrorHandler> handlers = region.handlers();
    assertEquals(1, handlers.size());
    assertEquals(BytecodeErrorKind.DIVISION_BY_ZERO, handlers.get(0).errorKind());
    assertEquals(15, handlers.get(0).entryPoint());
  }

  @Test
  void testReserveNullArgumentsThrowsException() {
    Label label = new Label();
    assertThrows(NullArgumentException.class, () -> registry.reserve(null, label, label));
    assertThrows(NullArgumentException.class, () -> registry.reserve(label, null, label));
    assertThrows(NullArgumentException.class, () -> registry.reserve(label, label, null));
  }

  @Test
  void testAddErrorHandlerNullArgumentsThrowsException() {
    Label label = new Label();
    int index = registry.reserve(label, label, label);
    assertThrows(NullArgumentException.class, () -> registry.addErrorHandler(index, null, label));
    assertThrows(NullArgumentException.class, () -> registry.addErrorHandler(index, BytecodeErrorKind.DIVISION_BY_ZERO, null));
  }

  @Test
  void testAddErrorHandlerInvalidRegionThrowsException() {
    Label label = new Label();
    assertThrows(InvalidArgumentException.class, () -> registry.addErrorHandler(999, BytecodeErrorKind.DIVISION_BY_ZERO, label));
  }

  @Test
  void testCompleteNonPendingRegionThrowsException() {
    assertThrows(InvalidArgumentException.class, () -> registry.complete(999));
  }

  @Test
  void testCompleteWithUnmarkedStartLabelThrowsException() {
    Label start = new Label();
    Label end = new Label();
    Label fallback = new Label();
    int index = registry.reserve(start, end, fallback);
    end.mark(20);
    fallback.mark(25);
    assertThrows(InvalidArgumentException.class, () -> registry.complete(index));
  }

  @Test
  void testCompleteWithUnmarkedEndLabelThrowsException() {
    Label start = new Label();
    Label end = new Label();
    Label fallback = new Label();
    int index = registry.reserve(start, end, fallback);
    start.mark(10);
    fallback.mark(25);
    assertThrows(InvalidArgumentException.class, () -> registry.complete(index));
  }

  @Test
  void testCompleteWithUnmarkedFallbackLabelThrowsException() {
    Label start = new Label();
    Label end = new Label();
    Label fallback = new Label();
    int index = registry.reserve(start, end, fallback);
    start.mark(10);
    end.mark(20);
    assertThrows(InvalidArgumentException.class, () -> registry.complete(index));
  }

  @Test
  void testCompleteWithUnmarkedHandlerLabelThrowsException() {
    Label start = new Label();
    Label end = new Label();
    Label fallback = new Label();
    Label handlerLabel = new Label();
    int index = registry.reserve(start, end, fallback);
    registry.addErrorHandler(index, BytecodeErrorKind.DIVISION_BY_ZERO, handlerLabel);
    start.mark(10);
    end.mark(20);
    fallback.mark(25);
    assertThrows(InvalidArgumentException.class, () -> registry.complete(index));
  }
}