package dev.morphe.bytecode.instructions.opcodes;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

class ArithmeticOpCodeTest extends AbstractOpCodeTest<ArithmeticOpCode> {

  @Override
  protected Stream<Arguments> operandCounts() {
    return Stream.of(
        Arguments.of(ArithmeticOpCode.ADD, 0),
        Arguments.of(ArithmeticOpCode.SUB, 0),
        Arguments.of(ArithmeticOpCode.MUL, 0),
        Arguments.of(ArithmeticOpCode.DIV, 0),
        Arguments.of(ArithmeticOpCode.MOD, 0),
        Arguments.of(ArithmeticOpCode.NEG, 0)
    );
  }
}