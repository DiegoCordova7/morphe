package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.UpdateOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.compiler.exception.operator.NullUpdateOperatorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateOpCodeResolverTest {

  @Test
  void shouldResolveIncrementOperator() {
    ArithmeticOpCode opCode = UpdateOpCodeResolver.resolve(UpdateOperator.INCREMENT);
    assertEquals(ArithmeticOpCode.ADD, opCode);
  }

  @Test
  void shouldResolveDecrementOperator() {
    ArithmeticOpCode opCode = UpdateOpCodeResolver.resolve(UpdateOperator.DECREMENT);
    assertEquals(ArithmeticOpCode.SUB, opCode);
  }

  @Test
  void shouldRejectNullOperator() {
    assertThrows(NullUpdateOperatorException.class, () -> UpdateOpCodeResolver.resolve(null));
  }
}