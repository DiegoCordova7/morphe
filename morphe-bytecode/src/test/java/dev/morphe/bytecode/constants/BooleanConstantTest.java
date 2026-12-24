package dev.morphe.bytecode.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BooleanConstantTest {

  @Test
  void createsConstantWithTrueValue() {
    BooleanConstant constant = new BooleanConstant(true);
    assertTrue(constant.value());
  }

  @Test
  void createsConstantWithFalseValue() {
    BooleanConstant constant = new BooleanConstant(false);
    assertFalse(constant.value());
  }

  @Test
  void considersEqualConstantsEqual() {
    assertEquals(new BooleanConstant(true), new BooleanConstant(true));
  }

  @Test
  void considersDifferentValuesDifferent() {
    assertNotEquals(new BooleanConstant(true), new BooleanConstant(false));
  }

  @Test
  void considersSameInstanceEqualToItself() {
    BooleanConstant constant = new BooleanConstant(true);
    assertEquals(constant, constant);
  }

  @Test
  void rejectsNullInEquality() {
    BooleanConstant constant = new BooleanConstant(true);
    assertNotEquals(constant, null);
  }

  @Test
  void rejectsDifferentTypeInEquality() {
    BooleanConstant constant = new BooleanConstant(true);
    assertNotEquals(constant, "true");
  }

  @Test
  void equalConstantsHaveEqualHashCode() {
    assertEquals(new BooleanConstant(true).hashCode(), new BooleanConstant(true).hashCode());
  }

  @Test
  void returnsExpectedStringRepresentation() {
    assertEquals("true", new BooleanConstant(true).toString());
    assertEquals("false", new BooleanConstant(false).toString());
  }
}