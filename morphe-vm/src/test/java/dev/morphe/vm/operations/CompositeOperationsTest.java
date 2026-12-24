package dev.morphe.vm.operations;

import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.PrimitiveBytecodeType;
import dev.morphe.bytecode.type.TraitBytecodeType;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.composite.CompositeValue;
import dev.morphe.runtime.value.primitive.StringValue;
import dev.morphe.runtime.value.primitive.numeric.IntegerValue;
import dev.morphe.runtime.value.reference.ReferenceValue;
import dev.morphe.vm.ExecutionContext;
import dev.morphe.vm.exception.internal.composite.InvalidCompositeReferenceException;
import dev.morphe.runtime.exception.type.TypeMismatchException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositeOperationsTest {

  @Test
  void shouldCreateCompositeAndAllocateItInHeap() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING),
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new StringValue("Diego"));
    context.stack().push(new IntegerValue(25));
    ReferenceValue reference = CompositeOperations.create(context, type);
    IValue stored = context.heap().load(reference.address());
    assertInstanceOf(CompositeValue.class, stored);
    CompositeValue composite = (CompositeValue) stored;
    assertEquals(new StringValue("Diego"), composite.get("name"));
    assertEquals(new IntegerValue(25), composite.get("age"));
  }

  @Test
  void shouldCreateCompositeUsingCorrectStackOrder() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING),
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new StringValue("Diego"));
    context.stack().push(new IntegerValue(25));
    ReferenceValue reference = CompositeOperations.create(context, type);
    CompositeValue composite = (CompositeValue) context.heap().load(reference.address());
    assertEquals(new StringValue("Diego"), composite.get("name"));
    assertEquals(new IntegerValue(25), composite.get("age"));
  }

  @Test
  void shouldConsumeFieldValuesFromStack() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING),
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new StringValue("Diego"));
    context.stack().push(new IntegerValue(25));
    CompositeOperations.create(context, type);
    assertTrue(context.stack().isEmpty());
  }

  @Test
  void shouldGetCompositeField() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING)
        )
    );
    context.stack().push(new StringValue("Diego"));
    ReferenceValue reference = CompositeOperations.create(context, type);
    IValue result = CompositeOperations.get(context, reference, "name");
    assertEquals(new StringValue("Diego"), result);
  }

  @Test
  void shouldSetCompositeField() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING)
        )
    );
    context.stack().push(new StringValue("Diego"));
    ReferenceValue reference = CompositeOperations.create(context, type);
    CompositeOperations.set(context, reference, "name", new StringValue("Carlos"));
    assertEquals(new StringValue("Carlos"), CompositeOperations.get(context, reference, "name"));
  }

  @Test
  void shouldRejectInvalidFieldTypeDuringCreation() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new StringValue("not an integer"));
    assertThrows(TypeMismatchException.class, () -> CompositeOperations.create(context, type));
  }

  @Test
  void shouldRejectInvalidFieldTypeDuringAssignment() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new IntegerValue(25));
    ReferenceValue reference = CompositeOperations.create(context, type);
    assertThrows(
        TypeMismatchException.class,
        () -> CompositeOperations.set(context, reference, "age", new StringValue("not an integer"))
    );
  }

  @Test
  void shouldRejectReferenceThatDoesNotPointToCompositeOnGet() {
    ExecutionContext context = new ExecutionContext();
    int address = context.heap().allocate(new StringValue("not a composite"));
    ReferenceValue reference = new ReferenceValue(address);
    assertThrows(InvalidCompositeReferenceException.class, () -> CompositeOperations.get(context, reference, "value"));
  }

  @Test
  void shouldRejectReferenceThatDoesNotPointToCompositeOnSet() {
    ExecutionContext context = new ExecutionContext();
    int address = context.heap().allocate(new StringValue("not a composite"));
    ReferenceValue reference = new ReferenceValue(address);
    assertThrows(
        InvalidCompositeReferenceException.class,
        () -> CompositeOperations.set(context, reference, "value", new StringValue("test"))
    );
  }

  @Test
  void shouldAllowUpdatingFieldWithCompatibleValue() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType type = new CompositeBytecodeType(
        "Person", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    context.stack().push(new IntegerValue(20));
    ReferenceValue reference = CompositeOperations.create(context, type);
    CompositeOperations.set(context, reference, "age", new IntegerValue(30));
    assertEquals(new IntegerValue(30), CompositeOperations.get(context, reference, "age"));
  }

  @Test
  void shouldMatchCompatibleCompositeShapes() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType typeA = new CompositeBytecodeType(
        "A", List.of(new CompositeBytecodeType.CompositeBytecodeField("id", PrimitiveBytecodeType.INTEGER))
    );
    CompositeBytecodeType typeB = new CompositeBytecodeType(
        "B", List.of(new CompositeBytecodeType.CompositeBytecodeField("id", PrimitiveBytecodeType.INTEGER))
    );
    context.stack().push(new IntegerValue(10));
    ReferenceValue refA = CompositeOperations.create(context, typeA);
    context.stack().push(new IntegerValue(10));
    ReferenceValue refB = CompositeOperations.create(context, typeB);
    assertTrue(CompositeOperations.match(context, refA, refB));
  }

  @Test
  void shouldRejectMatchWithInvalidReferences() {
    ExecutionContext context = new ExecutionContext();
    int addr = context.heap().allocate(new StringValue("not composite"));
    ReferenceValue invalidRef = new ReferenceValue(addr);
    CompositeBytecodeType type = new CompositeBytecodeType(
        "A", List.of(new CompositeBytecodeType.CompositeBytecodeField("id", PrimitiveBytecodeType.INTEGER))
    );
    context.stack().push(new IntegerValue(10));
    ReferenceValue validRef = CompositeOperations.create(context, type);
    assertThrows(InvalidCompositeReferenceException.class, () -> CompositeOperations.match(context, invalidRef, validRef));
    assertThrows(InvalidCompositeReferenceException.class, () -> CompositeOperations.match(context, validRef, invalidRef));
  }

  @Test
  void shouldSatisfyTraitSuccessfully() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType compositeType = new CompositeBytecodeType(
        "User", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("name", PrimitiveBytecodeType.STRING),
            new CompositeBytecodeType.CompositeBytecodeField("age", PrimitiveBytecodeType.INTEGER)
        )
    );
    TraitBytecodeType traitType = new TraitBytecodeType(
        "Named", List.of(
            new TraitBytecodeType.TraitBytecodeField("name", PrimitiveBytecodeType.STRING)
        )
    );
    context.stack().push(new StringValue("Diego"));
    context.stack().push(new IntegerValue(21));
    ReferenceValue reference = CompositeOperations.create(context, compositeType);
    assertTrue(CompositeOperations.satisfiesTrait(context, reference, traitType));
  }

  @Test
  void shouldRejectTraitSatisfactionWhenFieldIsMissing() {
    ExecutionContext context = new ExecutionContext();
    CompositeBytecodeType compositeType = new CompositeBytecodeType(
        "Item", List.of(
            new CompositeBytecodeType.CompositeBytecodeField("id", PrimitiveBytecodeType.INTEGER)
        )
    );
    TraitBytecodeType traitType = new TraitBytecodeType(
        "Named", List.of(
            new TraitBytecodeType.TraitBytecodeField("name", PrimitiveBytecodeType.STRING)
        )
    );
    context.stack().push(new IntegerValue(1));
    ReferenceValue reference = CompositeOperations.create(context, compositeType);
    assertFalse(CompositeOperations.satisfiesTrait(context, reference, traitType));
  }

  @Test
  void shouldRejectTraitSatisfactionWithInvalidReference() {
    ExecutionContext context = new ExecutionContext();
    int addr = context.heap().allocate(new StringValue("not composite"));
    ReferenceValue invalidRef = new ReferenceValue(addr);
    TraitBytecodeType traitType = new TraitBytecodeType(
        "Named", List.of(
            new TraitBytecodeType.TraitBytecodeField("name", PrimitiveBytecodeType.STRING)
        )
    );
    assertThrows(InvalidCompositeReferenceException.class, () -> CompositeOperations.satisfiesTrait(context, invalidRef, traitType));
  }
}