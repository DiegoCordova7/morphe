package dev.morphe.runtime.type.primitive;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.primitive.numeric.IntegerValue;
import dev.morphe.runtime.value.primitive.NullValue;
import dev.morphe.runtime.value.primitive.StringValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NullTypeTest {

  @Test
  void testSingletonInstance() {
    assertNotNull(NullType.INSTANCE);
    assertSame(NullType.INSTANCE, NullType.INSTANCE);
  }

  @Test
  void testReportsCorrectName() {
    assertEquals("null", NullType.INSTANCE.name());
  }

  @Test
  void testReportsCorrectKind() {
    assertEquals(TypeKind.NULL, NullType.INSTANCE.kind());
  }

  @Test
  void acceptsNullValue() {
    assertTrue(NullType.INSTANCE.accepts(new NullValue()));
  }

  @Test
  void rejectsNonNullValues() {
    assertFalse(NullType.INSTANCE.accepts(new IntegerValue(0)));
    assertFalse(NullType.INSTANCE.accepts(new StringValue("test")));
  }

  @Test
  void rejectsNullReference() {
    assertFalse(NullType.INSTANCE.accepts(null));
  }
}