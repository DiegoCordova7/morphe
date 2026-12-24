package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

class StackOpCodeTest
    extends AbstractOpCodeTest<StackOpCode> {

  @Override
  protected Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(StackOpCode.PUSH, 1),
        Arguments.of(StackOpCode.POP, 0),
        Arguments.of(StackOpCode.OVER, 0),
        Arguments.of(StackOpCode.DUP, 0),
        Arguments.of(StackOpCode.DUP2, 0),
        Arguments.of(StackOpCode.SWAP, 0),
        Arguments.of(StackOpCode.ROT, 0)
    );
  }
}