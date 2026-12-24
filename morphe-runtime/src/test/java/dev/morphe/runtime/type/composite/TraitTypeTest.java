package dev.morphe.runtime.type.composite;

import dev.morphe.runtime.exception.argument.NullArgumentException;
import dev.morphe.runtime.exception.field.DuplicateFieldException;
import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.type.primitive.IntegerType;
import dev.morphe.runtime.type.primitive.StringType;
import dev.morphe.runtime.value.composite.CompositeValue;
import dev.morphe.runtime.value.primitive.BooleanValue;
import dev.morphe.runtime.value.primitive.StringValue;
import dev.morphe.runtime.value.primitive.numeric.IntegerValue;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TraitTypeTest {

  @Test
  void storesTraitName() {
    TraitType trait = new TraitType("Named", List.of(new FieldType("name", StringType.INSTANCE)));
    assertEquals("Named", trait.name());
  }

  @Test
  void reportsCorrectKind() {
    TraitType trait = new TraitType("Named", List.of(new FieldType("name", StringType.INSTANCE)));
    assertEquals(TypeKind.TRAIT, trait.kind());
  }

  @Test
  void storesFields() {
    FieldType nameField = new FieldType("name", StringType.INSTANCE);
    TraitType trait = new TraitType("Named", List.of(nameField));
    assertEquals(List.of(nameField), trait.fields());
  }

  @Test
  void findsFieldByName() {
    FieldType nameField = new FieldType("name", StringType.INSTANCE);
    TraitType trait = new TraitType("Named", List.of(nameField));
    assertEquals(nameField, trait.field("name"));
  }

  @Test
  void returnsNullWhenFieldDoesNotExist() {
    TraitType trait = new TraitType("Named", List.of(new FieldType("name", StringType.INSTANCE)));
    assertNull(trait.field("unknown"));
  }

  @Test
  void reportsWhetherFieldExists() {
    TraitType trait = new TraitType("Named", List.of(new FieldType("name", StringType.INSTANCE)));
    assertTrue(trait.hasField("name"));
    assertFalse(trait.hasField("unknown"));
  }

  @Test
  void acceptsCompatibleCompositeValue() {
    TraitType trait = namedTrait();
    CompositeType userType = new CompositeType(
        "User", List.of(new FieldType("name", StringType.INSTANCE), new FieldType("age", IntegerType.INSTANCE))
    );
    CompositeValue value = new CompositeValue(
        userType, Map.of("name", new StringValue("Diego"), "age", new IntegerValue(21))
    );
    assertTrue(trait.accepts(value));
  }

  @Test
  void rejectsCompositeValueMissingField() {
    TraitType trait = namedTrait();
    CompositeType partialType = new CompositeType(
        "Partial", List.of(new FieldType("age", IntegerType.INSTANCE))
    );
    CompositeValue value = new CompositeValue(
        partialType, Map.of("age", new IntegerValue(21))
    );
    assertFalse(trait.accepts(value));
  }

  @Test
  void rejectsCompositeValueWithIncompatibleFieldType() {
    TraitType trait = namedTrait();
    CompositeType invalidType = new CompositeType(
        "Invalid", List.of(new FieldType("name", IntegerType.INSTANCE))
    );
    CompositeValue value = new CompositeValue(
        invalidType, Map.of("name", new IntegerValue(21))
    );
    assertFalse(trait.accepts(value));
  }

  @Test
  void rejectsNonCompositeValue() {
    TraitType trait = namedTrait();
    assertFalse(trait.accepts(new StringValue("Diego")));
    assertFalse(trait.accepts(new IntegerValue(21)));
    assertFalse(trait.accepts(new BooleanValue(true)));
  }

  @Test
  void rejectsNullValue() {
    TraitType trait = namedTrait();
    assertFalse(trait.accepts(null));
  }

  @Test
  void rejectsNullTraitName() {
    assertThrows(
        NullArgumentException.class, () -> new TraitType(null, List.of(new FieldType("name", StringType.INSTANCE)))
    );
  }

  @Test
  void rejectsNullFieldsList() {
    assertThrows(
        NullArgumentException.class, () -> new TraitType("Named", null)
    );
  }

  @Test
  void rejectsDuplicateFieldNames() {
    assertThrows(
        DuplicateFieldException.class,
        () -> new TraitType(
            "Named", List.of(new FieldType("name", StringType.INSTANCE), new FieldType("name", StringType.INSTANCE))
        )
    );
  }

  private TraitType namedTrait() {
    return new TraitType(
        "Named", List.of(new FieldType("name", StringType.INSTANCE))
    );
  }
}