package dev.morphe.bytecode.type;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class VoidBytecodeTypeTest {

  @Test
  void exposesSingletonInstance() {
    assertSame(VoidBytecodeType.INSTANCE, VoidBytecodeType.INSTANCE);
  }

  @Test
  void hasVoidKind() {
    assertEquals(BytecodeTypeKind.VOID, VoidBytecodeType.INSTANCE.kind());
  }
}