package dev.morphe.runtime.type;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.IValue;

/**
 * Represents a type in the Morphe runtime.
 *
 * <p>A type defines a name, a runtime kind, and the values
 * accepted by that type.</p>
 */
public interface IType {

  /**
   * Returns the name of this type.
   *
   * @return the type name
   */
  String name();

  /**
   * Returns the runtime kind of this type.
   *
   * @return the type kind
   */
  TypeKind kind();

  /**
   * Determines whether the given value is accepted by this type.
   *
   * <p>The result may depend on the type's nullability rules.</p>
   *
   * @param value the value to validate against this type
   * @return {@code true} if the value is accepted by this type;
   *     {@code false} otherwise
   */
  boolean accepts(IValue value);
}