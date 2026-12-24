package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IOOpCodeTest {

  @ParameterizedTest
  @EnumSource(IOOpCode.class)
  void declaresNoOperands(IOOpCode opcode) {
    assertEquals(0, opcode.operandCount());
  }
}