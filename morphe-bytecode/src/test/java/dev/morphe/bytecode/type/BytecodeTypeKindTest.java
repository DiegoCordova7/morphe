package dev.morphe.bytecode.type;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class BytecodeTypeKindTest {

  @Test
  void containsExpectedKinds() {
    assertArrayEquals(
        new BytecodeTypeKind[] {
            BytecodeTypeKind.VOID,
            BytecodeTypeKind.INTEGER,
            BytecodeTypeKind.DOUBLE,
            BytecodeTypeKind.BOOLEAN,
            BytecodeTypeKind.STRING,
            BytecodeTypeKind.ARRAY,
            BytecodeTypeKind.COMPOSITE,
            BytecodeTypeKind.TRAIT,
            BytecodeTypeKind.FUNCTION
        },
        BytecodeTypeKind.values()
    );
  }
}