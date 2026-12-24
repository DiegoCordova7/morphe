package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LogicalOpCodeTest {

  @ParameterizedTest
  @EnumSource(LogicalOpCode.class)
  void declaresNoOperands(LogicalOpCode opcode) {
    assertEquals(0, opcode.operandCount());
  }
}