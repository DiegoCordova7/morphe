package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

class ArrayOpCodeTest extends AbstractOpCodeTest<ArrayOpCode> {

  @Override
  protected Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(ArrayOpCode.ARRAY_NEW, 1),
        Arguments.of(ArrayOpCode.ARRAY_NEW_MULTI, 2),
        Arguments.of(ArrayOpCode.ARRAY_GET, 0),
        Arguments.of(ArrayOpCode.ARRAY_SET, 0),
        Arguments.of(ArrayOpCode.ARRAY_LENGTH, 0)
    );
  }
}