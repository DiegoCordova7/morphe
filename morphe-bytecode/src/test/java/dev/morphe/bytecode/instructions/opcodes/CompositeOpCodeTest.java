package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompositeOpCodeTest {

  @ParameterizedTest
  @EnumSource(CompositeOpCode.class)
  void verifiesOperandCounts(CompositeOpCode opcode) {
    int expectedOperands = switch (opcode) {
      case COMPOSITE_NEW, GET_FIELD, SET_FIELD, TRAIT_SATISFIES -> 1;
      case STRUCT_MATCH -> 0;
    };
    assertEquals(expectedOperands, opcode.operandCount());
  }
}