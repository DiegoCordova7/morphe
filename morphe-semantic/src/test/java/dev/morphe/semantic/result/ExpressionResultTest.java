package dev.morphe.semantic.result;

import dev.morphe.ast.type.PrimitiveType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionResultTest {

  @Test
  void createsResultWithCorrectTypeAndAssignability() {
    ExpressionResult result = new ExpressionResult(PrimitiveType.INTEGER, true);
    assertEquals(PrimitiveType.INTEGER, result.type());
    assertTrue(result.assignable());
    assertTrue(result.mutable());
  }

  @Test
  void nonAssignableExpressionIsNotMutable() {
    ExpressionResult result = new ExpressionResult(PrimitiveType.INTEGER, false);
    assertEquals(PrimitiveType.INTEGER, result.type());
    assertFalse(result.assignable());
    assertFalse(result.mutable());
  }

  @Test
  void immutableTypeIsNotMutableEvenIfAssignable() {
    ExpressionResult result = new ExpressionResult(PrimitiveType.STRING, true);
    assertEquals(PrimitiveType.STRING, result.type());
    assertTrue(result.assignable());
    assertTrue(result.mutable());
  }
}