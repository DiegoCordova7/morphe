package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.AssignmentOperator;
import dev.morphe.bytecode.instructions.opcodes.ArithmeticOpCode;
import dev.morphe.compiler.exception.operator.NullAssignmentOperatorException;
import dev.morphe.compiler.exception.operator.UnsupportedArithmeticOperatorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArithmeticOpCodeResolverTest {

  @Test
  void shouldResolveAddOperator() {
    assertEquals(ArithmeticOpCode.ADD, ArithmeticOpCodeResolver.resolve(AssignmentOperator.ADD));
  }

  @Test
  void shouldResolveSubtractOperator() {
    assertEquals(ArithmeticOpCode.SUB, ArithmeticOpCodeResolver.resolve(AssignmentOperator.SUBTRACT));
  }

  @Test
  void shouldResolveMultiplyOperator() {
    assertEquals(ArithmeticOpCode.MUL, ArithmeticOpCodeResolver.resolve(AssignmentOperator.MULTIPLY));
  }

  @Test
  void shouldResolveDivideOperator() {
    assertEquals(ArithmeticOpCode.DIV, ArithmeticOpCodeResolver.resolve(AssignmentOperator.DIVIDE));
  }

  @Test
  void shouldResolveModuloOperator() {
    assertEquals(ArithmeticOpCode.MOD, ArithmeticOpCodeResolver.resolve(AssignmentOperator.MODULO));
  }

  @Test
  void shouldRejectNullOperator() {
    assertThrows(NullAssignmentOperatorException.class, () -> ArithmeticOpCodeResolver.resolve(null));
  }

  @Test
  void shouldRejectUnsupportedAssignOperator() {
    assertThrows(UnsupportedArithmeticOperatorException.class, () -> ArithmeticOpCodeResolver.resolve(AssignmentOperator.ASSIGN));
  }
}