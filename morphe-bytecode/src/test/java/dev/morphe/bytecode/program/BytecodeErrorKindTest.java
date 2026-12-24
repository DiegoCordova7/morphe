package dev.morphe.bytecode.program;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class BytecodeErrorKindTest {

  @Test
  void containsExpectedKinds() {
    assertArrayEquals(
        new BytecodeErrorKind[] {
            BytecodeErrorKind.DIVISION_BY_ZERO,
            BytecodeErrorKind.MODULO_BY_ZERO,
            BytecodeErrorKind.INVALID_ARRAY_INDEX
        },
        BytecodeErrorKind.values()
    );
  }
}