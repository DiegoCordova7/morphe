package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScopeOpCodeTest {

  @ParameterizedTest
  @MethodSource("operandCounts")
  void declaresExpectedOperandCount(ScopeOpCode opcode, int expectedCount) {
    assertEquals(expectedCount, opcode.operandCount());
  }

  static Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(ScopeOpCode.DECLARE, 1),
        Arguments.of(ScopeOpCode.STORE, 1),
        Arguments.of(ScopeOpCode.LOAD, 1),
        Arguments.of(ScopeOpCode.LOAD_CAPTURE, 1),
        Arguments.of(ScopeOpCode.STORE_CAPTURE, 1),
        Arguments.of(ScopeOpCode.ENTER_SCOPE, 0),
        Arguments.of(ScopeOpCode.EXIT_SCOPE, 0)
    );
  }
}