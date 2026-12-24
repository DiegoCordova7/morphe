package dev.morphe.runtime.type.composite;

import dev.morphe.runtime.exception.argument.NullArgumentException;
import dev.morphe.runtime.exception.field.DuplicateFieldException;
import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.type.IType;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.composite.CompositeValue;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents a reusable set of field definitions (a trait) that can be
 * satisfied or implemented by composite types.
 */
public final class TraitType implements IType {

  /** The unique name of this trait. */
  private final String name;

  /** The ordered list of fields defined by this trait. */
  private final List<FieldType> fields;

  /** The mapping of field names to their corresponding field types. */
  private final Map<String, FieldType> fieldsByName;

  /**
   * Constructs a new {@code TraitType} with the specified name and fields.
   *
   * @param name the name of the trait
   * @param fields the list of fields comprising the trait
   * @throws NullArgumentException if {@code name}, {@code fields}, or any field is {@code null}
   * @throws DuplicateFieldException if multiple fields have the same name
   */
  public TraitType(String name, List<FieldType> fields) {
    if (name == null) throw new NullArgumentException("name");
    if (fields == null) throw new NullArgumentException("fields");
    validateFields(name, fields);
    this.name = name;
    this.fields = List.copyOf(fields);
    this.fieldsByName = this.fields.stream().collect(Collectors.toUnmodifiableMap(FieldType::name, field -> field));
  }

  /**
   * Returns the unique name of this trait.
   *
   * @return the trait name
   */
  @Override
  public String name() {
    return name;
  }

  /**
   * Returns the runtime kind of this type.
   *
   * @return the type kind, specifically {@link TypeKind#TRAIT}
   */
  @Override
  public TypeKind kind() {
    return TypeKind.TRAIT;
  }

  /**
   * Determines whether the given value is accepted by this trait.
   *
   * <p>A value is accepted if it is a non-null {@link CompositeValue} that contains
   * all fields defined by this trait with compatible types.</p>
   *
   * @param value the value to validate against this trait
   * @return {@code true} if the value is accepted by this trait; {@code false} otherwise
   */
  @Override
  public boolean accepts(IValue value) {
    if (value == null) return false;
    if (!(value instanceof CompositeValue composite)) return false;
    for (FieldType expectedField : fields) {
      String fieldName = expectedField.name();
      if (!composite.type().hasField(fieldName)) return false;
      IValue fieldValue = composite.get(fieldName);
      if (fieldValue == null) return false;
      if (!expectedField.type().accepts(fieldValue)) return false;
    }
    return true;
  }

  /**
   * Returns an unmodifiable list of the fields defined by this trait.
   *
   * @return the trait fields
   */
  public List<FieldType> fields() {
    return fields;
  }

  /**
   * Retrieves a specific field definition by name.
   *
   * @param fieldName the name of the field to retrieve
   * @return the field definition, or {@code null} if it does not exist in this trait
   * @throws NullArgumentException if {@code fieldName} is {@code null}
   */
  public FieldType field(String fieldName) {
    if (fieldName == null) throw new NullArgumentException("fieldName");
    return fieldsByName.get(fieldName);
  }

  /**
   * Determines whether this trait defines a field with the specified name.
   *
   * @param fieldName the field name
   * @return {@code true} if the field exists; {@code false} otherwise
   * @throws NullArgumentException if {@code fieldName} is {@code null}
   */
  public boolean hasField(String fieldName) {
    if (fieldName == null) throw new NullArgumentException("fieldName");
    return fieldsByName.containsKey(fieldName);
  }

  /**
   * Validates the fields declared by this trait type.
   *
   * @param typeName the name of the trait type
   * @param fields the fields to validate
   * @throws NullArgumentException if any field is {@code null}
   * @throws DuplicateFieldException if multiple fields have the same name
   */
  private void validateFields(String typeName, List<FieldType> fields) {
    fields.forEach(field -> {
      if (field == null) throw new NullArgumentException("field");
    });
    Set<String> names = new HashSet<>();
    fields.forEach(field -> {
      if (!names.add(field.name())) throw new DuplicateFieldException(field.name(), typeName);
    });
  }

  /**
   * Returns a string representation of this trait type.
   *
   * @return a formatted string containing the trait name and its fields
   */
  @Override
  public String toString() {
    return "trait " + name + " " + fieldsByName.keySet();
  }
}