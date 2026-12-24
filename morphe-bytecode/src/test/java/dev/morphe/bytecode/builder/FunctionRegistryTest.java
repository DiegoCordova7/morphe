package dev.morphe.bytecode.builder;

import dev.morphe.bytecode.exception.argument.NullArgumentException;
import dev.morphe.bytecode.exception.state.FunctionEntryPointNotMarkedException;
import dev.morphe.bytecode.exception.state.FunctionNotPendingException;
import dev.morphe.bytecode.program.CaptureDefinition;
import dev.morphe.bytecode.program.FunctionDefinition;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FunctionRegistryTest {

  private FunctionRegistry registry;
  private FunctionBytecodeType mockType;

  @BeforeEach
  void setUp() {
    registry = new FunctionRegistry();
    mockType = new FunctionBytecodeType(List.of(), VoidBytecodeType.INSTANCE);
  }

  @Test
  void testRegisterFunctionSuccessfully() {
    FunctionDefinition def = new FunctionDefinition("testFunc", mockType, 0, List.of());
    int index = registry.register(def);
    assertEquals(0, index);
    assertEquals(1, registry.functions().size());
    assertEquals(def, registry.functions().get(0));
    assertTrue(registry.contains(0));
    assertFalse(registry.contains(1));
    assertFalse(registry.hasPendingFunctions());
  }

  @Test
  void testRegisterNullFunctionThrowsException() {
    assertThrows(NullArgumentException.class, () -> registry.register(null));
  }

  @Test
  void testReserveAndCompleteFunctionSuccessfully() {
    Label entryPoint = new Label();
    int index = registry.reserve("myFunc", mockType, entryPoint);
    assertTrue(registry.hasPendingFunctions());
    assertTrue(registry.contains(index));
    entryPoint.mark(42);
    List<CaptureDefinition> captures = List.of();
    registry.complete(index, captures);
    assertFalse(registry.hasPendingFunctions());
    List<FunctionDefinition> functions = registry.functions();
    assertEquals(1, functions.size());
    FunctionDefinition completed = functions.get(0);
    assertEquals("myFunc", completed.name());
    assertEquals(mockType, completed.type());
    assertEquals(42, completed.entryPoint());
    assertEquals(captures, completed.captures());
  }

  @Test
  void testReserveNullArgumentsThrowsException() {
    Label label = new Label();
    assertThrows(NullArgumentException.class, () -> registry.reserve(null, mockType, label));
    assertThrows(NullArgumentException.class, () -> registry.reserve("name", null, label));
    assertThrows(NullArgumentException.class, () -> registry.reserve("name", mockType, null));
  }

  @Test
  void testCompleteWithNullCapturesThrowsException() {
    Label label = new Label();
    int index = registry.reserve("func", mockType, label);
    assertThrows(NullArgumentException.class, () -> registry.complete(index, null));
  }

  @Test
  void testCompleteNonPendingFunctionThrowsException() {
    assertThrows(FunctionNotPendingException.class, () -> registry.complete(999, List.of()));
  }

  @Test
  void testCompleteUnmarkedEntryPointThrowsException() {
    Label entryPoint = new Label();
    int index = registry.reserve("func", mockType, entryPoint);
    assertThrows(FunctionEntryPointNotMarkedException.class, () -> registry.complete(index, List.of()));
  }

  @Test
  void testContainsIndexValidation() {
    assertFalse(registry.contains(0));
    assertFalse(registry.contains(-1));
    registry.register(new FunctionDefinition("f1", mockType, 0, List.of()));
    assertTrue(registry.contains(0));
    assertFalse(registry.contains(1));
  }
}