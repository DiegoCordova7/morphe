package dev.morphe.bytecode.type;

import dev.morphe.bytecode.exception.argument.NullArgumentException;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TraitBytecodeTypeTest {

  @Test
  void testCreateTraitBytecodeTypeSuccessfully() {
    IBytecodeType fieldType = PrimitiveBytecodeType.INTEGER;
    TraitBytecodeType.TraitBytecodeField field = new TraitBytecodeType.TraitBytecodeField("id", fieldType);
    TraitBytecodeType trait = new TraitBytecodeType("Identifiable", List.of(field));
    assertEquals("Identifiable", trait.name());
    assertEquals(1, trait.fields().size());
    assertEquals(field, trait.fields().get(0));
    assertEquals(BytecodeTypeKind.TRAIT, trait.kind());
  }

  @Test
  void testConstructorNullArgumentsThrowsException() {
    IBytecodeType fieldType = PrimitiveBytecodeType.INTEGER;
    TraitBytecodeType.TraitBytecodeField field = new TraitBytecodeType.TraitBytecodeField("id", fieldType);
    assertThrows(NullArgumentException.class, () -> new TraitBytecodeType(null, List.of(field)));
    assertThrows(NullArgumentException.class, () -> new TraitBytecodeType("Identifiable", null));
  }

  @Test
  void testConstructorNullFieldInListThrowsException() {
    assertThrows(NullArgumentException.class, () -> new TraitBytecodeType("Identifiable", Collections.singletonList((TraitBytecodeType.TraitBytecodeField) null)));
  }

  @Test
  void testTraitBytecodeFieldValidation() {
    IBytecodeType fieldType = PrimitiveBytecodeType.INTEGER;
    assertThrows(NullArgumentException.class, () -> new TraitBytecodeType.TraitBytecodeField(null, fieldType));
    assertThrows(NullArgumentException.class, () -> new TraitBytecodeType.TraitBytecodeField("name", null));
    TraitBytecodeType.TraitBytecodeField field = new TraitBytecodeType.TraitBytecodeField("name", fieldType);
    assertEquals("name", field.name());
    assertEquals(fieldType, field.type());
  }
}