package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CallOpCodeTest {

  @ParameterizedTest
  @MethodSource("operandCounts")
  void declaresExpectedOperandCount(CallOpCode opcode, int expectedCount) {
    assertEquals(expectedCount, opcode.operandCount());
  }

  static Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(CallOpCode.CALL, 2),
        Arguments.of(CallOpCode.CALL_VALUE, 0),
        Arguments.of(CallOpCode.CREATE_CLOSURE, 1),
        Arguments.of(CallOpCode.RETURN, 0)
    );
  }
}