package dev.morphe.semantic.natives;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReadNativeFunctionTest {

  @Test
  void testReadFunctionCreationAndGetters() {
    ReadNativeFunction readFn = new ReadNativeFunction("readInteger", PrimitiveType.INTEGER);
    assertEquals("readInteger", readFn.name());
    assertNotNull(readFn.type());
    assertTrue(readFn.type().parameterTypes().isEmpty());
    assertEquals(PrimitiveType.INTEGER, readFn.type().returnType());
  }

  @Test
  void testConstructorNullArgumentsThrowException() {
    assertThrows(NullSemanticArgumentException.class, () -> new ReadNativeFunction(null, PrimitiveType.STRING));
    assertThrows(NullSemanticArgumentException.class, () -> new ReadNativeFunction("readString", null));
  }

  @Test
  void testEqualityAndHashCode() {
    ReadNativeFunction fn1 = new ReadNativeFunction("readString", PrimitiveType.STRING);
    ReadNativeFunction fn2 = new ReadNativeFunction("readString", PrimitiveType.STRING);
    ReadNativeFunction fn3 = new ReadNativeFunction("readInt", PrimitiveType.INTEGER);
    assertEquals(fn1, fn2);
    assertEquals(fn1.hashCode(), fn2.hashCode());
    assertNotEquals(fn1, fn3);
    assertNotEquals(fn1, null);
    assertNotEquals(fn1, "not a read function");
  }
}