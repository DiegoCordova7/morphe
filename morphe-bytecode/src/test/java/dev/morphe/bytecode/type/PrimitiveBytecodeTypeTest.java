package dev.morphe.bytecode.type;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimitiveBytecodeTypeTest {

  @Test
  void integerHasIntegerKind() {
    assertEquals(BytecodeTypeKind.INTEGER, PrimitiveBytecodeType.INTEGER.kind());
  }

  @Test
  void doubleHasDoubleKind() {
    assertEquals(BytecodeTypeKind.DOUBLE, PrimitiveBytecodeType.DOUBLE.kind());
  }

  @Test
  void booleanHasBooleanKind() {
    assertEquals(BytecodeTypeKind.BOOLEAN, PrimitiveBytecodeType.BOOLEAN.kind());
  }

  @Test
  void stringHasStringKind() {
    assertEquals(BytecodeTypeKind.STRING, PrimitiveBytecodeType.STRING.kind());
  }
}