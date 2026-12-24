package dev.morphe.bytecode.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoubleConstantTest {

  @Test
  void preservesValue() {
    assertEquals(3.14, new DoubleConstant(3.14).value());
  }

  @Test
  void preservesNegativeValue() {
    assertEquals(-3.14, new DoubleConstant(-3.14).value());
  }

  @Test
  void considersEqualValuesEqual() {
    assertEquals(new DoubleConstant(3.14), new DoubleConstant(3.14));
  }

  @Test
  void considersDifferentValuesDifferent() {
    assertNotEquals(new DoubleConstant(3.14), new DoubleConstant(2.71));
  }

  @Test
  void considersSameInstanceEqualToItself() {
    DoubleConstant constant = new DoubleConstant(3.14);
    assertEquals(constant, constant);
  }

  @Test
  void rejectsNullInEquality() {
    DoubleConstant constant = new DoubleConstant(3.14);
    assertNotEquals(constant, null);
  }

  @Test
  void rejectsDifferentTypeInEquality() {
    DoubleConstant constant = new DoubleConstant(3.14);
    assertNotEquals(constant, "3.14");
  }

  @Test
  void equalConstantsHaveEqualHashCode() {
    assertEquals(new DoubleConstant(3.14).hashCode(), new DoubleConstant(3.14).hashCode());
  }

  @Test
  void returnsExpectedStringRepresentation() {
    assertEquals("3.14", new DoubleConstant(3.14).toString());
    assertEquals("-3.14", new DoubleConstant(-3.14).toString());
  }
}