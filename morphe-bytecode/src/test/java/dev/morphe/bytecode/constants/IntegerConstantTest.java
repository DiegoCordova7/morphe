package dev.morphe.bytecode.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntegerConstantTest {

  @Test
  void preservesValue() {
    assertEquals(42, new IntegerConstant(42).value());
  }

  @Test
  void preservesNegativeValue() {
    assertEquals(-42, new IntegerConstant(-42).value());
  }

  @Test
  void preservesIntegerBounds() {
    assertEquals(Integer.MIN_VALUE, new IntegerConstant(Integer.MIN_VALUE).value());
    assertEquals(Integer.MAX_VALUE, new IntegerConstant(Integer.MAX_VALUE).value());
  }

  @Test
  void considersEqualConstantsEqual() {
    assertEquals(new IntegerConstant(42), new IntegerConstant(42));
  }

  @Test
  void considersDifferentValuesDifferent() {
    assertNotEquals(
        new IntegerConstant(42),
        new IntegerConstant(43)
    );
  }

  @Test
  void considersSameInstanceEqualToItself() {
    IntegerConstant constant = new IntegerConstant(42);
    assertEquals(constant, constant);
  }

  @Test
  void rejectsNullInEquality() {
    IntegerConstant constant = new IntegerConstant(42);
    assertNotEquals(constant, null);
  }

  @Test
  void rejectsDifferentTypeInEquality() {
    IntegerConstant constant = new IntegerConstant(42);
    assertNotEquals(constant, "42");
  }

  @Test
  void equalConstantsHaveEqualHashCode() {
    assertEquals(new IntegerConstant(42).hashCode(), new IntegerConstant(42).hashCode());
  }

  @Test
  void returnsExpectedStringRepresentation() {
    assertEquals("42", new IntegerConstant(42).toString());
    assertEquals("-42", new IntegerConstant(-42).toString());
  }
}