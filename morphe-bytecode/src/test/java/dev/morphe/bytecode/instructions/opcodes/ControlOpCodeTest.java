package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ControlOpCodeTest {

  @ParameterizedTest
  @MethodSource("operandCounts")
  void declaresExpectedOperandCount(ControlOpCode opcode, int expectedCount) {
    assertEquals(expectedCount, opcode.operandCount());
  }

  static Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(ControlOpCode.HALT, 0),
        Arguments.of(ControlOpCode.JMP, 1),
        Arguments.of(ControlOpCode.JMP_IF_FALSE, 1),
        Arguments.of(ControlOpCode.JMP_IF_TRUE, 1)
    );
  }
}