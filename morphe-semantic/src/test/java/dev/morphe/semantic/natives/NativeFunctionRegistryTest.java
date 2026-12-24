package dev.morphe.semantic.natives;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.natives.NativeFunctionAlreadyRegisteredException;
import dev.morphe.semantic.exception.natives.UnknownNativeFunctionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class NativeFunctionRegistryTest {

  private NativeFunctionRegistry registry;

  @BeforeEach
  void setUp() {
    registry = new NativeFunctionRegistry();
  }

  @Test
  void testRegisterAndResolveValidFunction() {
    INativeFunction customFn = new ReadNativeFunction("customRead", PrimitiveType.STRING);
    registry.register(customFn);
    assertTrue(registry.contains("customRead"));
    assertEquals(customFn, registry.resolve("customRead"));
  }

  @Test
  void testRegisterNullFunctionThrowsException() {
    assertThrows(NullSemanticArgumentException.class, () -> registry.register(null));
  }

  @Test
  void testRegisterDuplicateFunctionThrowsException() {
    INativeFunction fn1 = new PrintNativeFunction();
    INativeFunction fn2 = new PrintNativeFunction();
    registry.register(fn1);
    assertThrows(NativeFunctionAlreadyRegisteredException.class, () -> registry.register(fn2));
  }

  @Test
  void testResolveUnknownFunctionThrowsException() {
    assertThrows(UnknownNativeFunctionException.class, () -> registry.resolve("nonExistent"));
  }

  @Test
  void testResolveWithNullNameThrowsException() {
    assertThrows(NullSemanticArgumentException.class, () -> registry.resolve(null));
  }

  @Test
  void testContainsWithNullNameThrowsException() {
    assertThrows(NullSemanticArgumentException.class, () -> registry.contains(null));
  }

  @Test
  void testDefaultsRegistryContainsAllBuiltIns() {
    NativeFunctionRegistry defaultRegistry = NativeFunctionRegistry.defaults();
    assertTrue(defaultRegistry.contains("print"));
    assertTrue(defaultRegistry.contains("readString"));
    assertTrue(defaultRegistry.contains("readInteger"));
    assertTrue(defaultRegistry.contains("readDouble"));
    assertTrue(defaultRegistry.contains("readBoolean"));
    assertNotNull(defaultRegistry.resolve("print"));
    assertNotNull(defaultRegistry.resolve("readString"));
  }

  @Test
  void testFunctionsCollectionReturnsAllRegistered() {
    registry.register(new PrintNativeFunction());
    registry.register(new ReadNativeFunction("readCustom", PrimitiveType.INTEGER));
    Collection<INativeFunction> functions = registry.functions();
    assertEquals(2, functions.size());
  }

  @Test
  void testReadNativeFunctionEqualityAndHashCode() {
    ReadNativeFunction fn1 = new ReadNativeFunction("testRead", PrimitiveType.BOOLEAN);
    ReadNativeFunction fn2 = new ReadNativeFunction("testRead", PrimitiveType.BOOLEAN);
    ReadNativeFunction fn3 = new ReadNativeFunction("otherRead", PrimitiveType.BOOLEAN);
    assertEquals(fn1, fn2);
    assertEquals(fn1.hashCode(), fn2.hashCode());
    assertNotEquals(fn1, fn3);
    assertNotEquals(fn1, null);
    assertNotEquals(fn1, "not a function");
  }

  @Test
  void testReadNativeFunctionNullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> new ReadNativeFunction(null, PrimitiveType.STRING));
    assertThrows(NullSemanticArgumentException.class, () -> new ReadNativeFunction("read", null));
  }
}