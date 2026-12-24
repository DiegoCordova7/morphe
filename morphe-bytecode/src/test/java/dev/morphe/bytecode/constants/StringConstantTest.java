package dev.morphe.bytecode.constants;

import dev.morphe.bytecode.exception.argument.NullArgumentException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringConstantTest {

  @Test
  void preservesValue() {
    assertEquals("hello", new StringConstant("hello").value());
  }

  @Test
  void acceptsEmptyString() {
    assertEquals("", new StringConstant("").value());
  }

  @Test
  void rejectsNullValue() {
    assertThrows(NullArgumentException.class, () -> new StringConstant(null));
  }

  @Test
  void considersEqualConstantsEqual() {
    assertEquals(new StringConstant("hello"), new StringConstant("hello"));
  }

  @Test
  void considersDifferentValuesDifferent() {
    assertNotEquals(new StringConstant("hello"), new StringConstant("world"));
  }

  @Test
  void considersSameInstanceEqualToItself() {
    StringConstant constant = new StringConstant("hello");
    assertEquals(constant, constant);
  }

  @Test
  void rejectsNullInEquality() {
    StringConstant constant = new StringConstant("hello");
    assertNotEquals(constant, null);
  }

  @Test
  void rejectsDifferentTypeInEquality() {
    StringConstant constant = new StringConstant("hello");
    assertNotEquals(constant, 42);
  }

  @Test
  void equalConstantsHaveEqualHashCode() {
    assertEquals(new StringConstant("hello").hashCode(), new StringConstant("hello").hashCode());
  }

  @Test
  void returnsExpectedStringRepresentation() {
    assertEquals("hello", new StringConstant("hello").toString());
  }
}