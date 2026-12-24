package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
abstract class AbstractOpCodeTest<T extends Enum<T> & IOpCode> {

  protected abstract Stream<Arguments> operandCounts();

  @ParameterizedTest
  @MethodSource("operandCounts")
  void declaresExpectedOperandCount(T opcode, int expectedCount) {
    assertEquals(expectedCount, opcode.operandCount());
  }
}