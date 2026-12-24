package dev.morphe.semantic.natives;

import dev.morphe.ast.type.AnyType;
import dev.morphe.ast.type.PrimitiveType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintNativeFunctionTest {

  @Test
  void testPrintFunctionProperties() {
    PrintNativeFunction printFn = new PrintNativeFunction();
    assertEquals("print", printFn.name());
    assertNotNull(printFn.type());
    assertEquals(1, printFn.type().parameterTypes().size());
    assertEquals(AnyType.ANY, printFn.type().parameterTypes().get(0));
    assertEquals(PrimitiveType.VOID, printFn.type().returnType());
  }

  @Test
  void testPrintFunctionEqualityAndHashCode() {
    PrintNativeFunction fn1 = new PrintNativeFunction();
    PrintNativeFunction fn2 = new PrintNativeFunction();
    assertEquals(fn1, fn2);
    assertEquals(fn1.hashCode(), fn2.hashCode());
    assertNotEquals(fn1, null);
    assertNotEquals(fn1, "not a print function");
  }
}