package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.UnaryOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.bytecode.instructions.opcodes.LogicalOpCode;
import dev.morphe.compiler.exception.operator.NullUnaryOperatorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnaryOpCodeResolverTest {

  @Test
  void shouldResolveMinusOperator() {
    IOpCode opCode = UnaryOpCodeResolver.resolve(UnaryOperator.MINUS);
    assertEquals(ArithmeticOpCode.NEG, opCode);
  }

  @Test
  void shouldResolveNotOperator() {
    IOpCode opCode = UnaryOpCodeResolver.resolve(UnaryOperator.NOT);
    assertEquals(LogicalOpCode.NOT, opCode);
  }

  @Test
  void shouldRejectNullOperator() {
    assertThrows(NullUnaryOperatorException.class, () -> UnaryOpCodeResolver.resolve(null));
  }
}