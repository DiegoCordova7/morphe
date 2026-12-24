package dev.morphe.compiler.operator;

import dev.morphe.ast.operator.BinaryOperator;
import dev.morphe.bytecode.instructions.opcodes.*;
import dev.morphe.compiler.exception.operator.NullBinaryOperatorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryOpCodeResolverTest {

  @Test
  void shouldResolveAddOperator() {
    assertEquals(ArithmeticOpCode.ADD, BinaryOpCodeResolver.resolve(BinaryOperator.ADD));
  }

  @Test
  void shouldResolveSubtractOperator() {
    assertEquals(ArithmeticOpCode.SUB, BinaryOpCodeResolver.resolve(BinaryOperator.SUBTRACT));
  }

  @Test
  void shouldResolveMultiplyOperator() {
    assertEquals(ArithmeticOpCode.MUL, BinaryOpCodeResolver.resolve(BinaryOperator.MULTIPLY));
  }

  @Test
  void shouldResolveDivideOperator() {
    assertEquals(ArithmeticOpCode.DIV, BinaryOpCodeResolver.resolve(BinaryOperator.DIVIDE));
  }

  @Test
  void shouldResolveModuloOperator() {
    assertEquals(ArithmeticOpCode.MOD, BinaryOpCodeResolver.resolve(BinaryOperator.MODULO));
  }

  @Test
  void shouldResolveEqualOperator() {
    assertEquals(ComparisonOpCode.EQ, BinaryOpCodeResolver.resolve(BinaryOperator.EQUAL));
  }

  @Test
  void shouldResolveNotEqualOperator() {
    assertEquals(ComparisonOpCode.NEQ, BinaryOpCodeResolver.resolve(BinaryOperator.NOT_EQUAL));
  }

  @Test
  void shouldResolveStructMatchOperator() {
    assertEquals(CompositeOpCode.STRUCT_MATCH, BinaryOpCodeResolver.resolve(BinaryOperator.STRUCT_MATCH));
  }

  @Test
  void shouldResolveIsOperator() {
    assertEquals(CompositeOpCode.TRAIT_SATISFIES, BinaryOpCodeResolver.resolve(BinaryOperator.IS));
  }

  @Test
  void shouldResolveGreaterOperator() {
    assertEquals(ComparisonOpCode.GT, BinaryOpCodeResolver.resolve(BinaryOperator.GREATER));
  }

  @Test
  void shouldResolveGreaterOrEqualOperator() {
    assertEquals(ComparisonOpCode.GTE, BinaryOpCodeResolver.resolve(BinaryOperator.GREATER_OR_EQUAL));
  }

  @Test
  void shouldResolveLessOperator() {
    assertEquals(ComparisonOpCode.LT, BinaryOpCodeResolver.resolve(BinaryOperator.LESS));
  }

  @Test
  void shouldResolveLessOrEqualOperator() {
    assertEquals(ComparisonOpCode.LTE, BinaryOpCodeResolver.resolve(BinaryOperator.LESS_OR_EQUAL));
  }

  @Test
  void shouldResolveAndOperator() {
    assertEquals(LogicalOpCode.AND, BinaryOpCodeResolver.resolve(BinaryOperator.AND));
  }

  @Test
  void shouldResolveOrOperator() {
    assertEquals(LogicalOpCode.OR, BinaryOpCodeResolver.resolve(BinaryOperator.OR));
  }

  @Test
  void shouldRejectNullOperator() {
    assertThrows(NullBinaryOperatorException.class, () -> BinaryOpCodeResolver.resolve(null));
  }
}