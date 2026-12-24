package dev.morphe.runtime.type.primitive;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.primitive.BooleanValue;
import dev.morphe.runtime.value.primitive.NullValue;

/**
 * Represents the Boolean primitive type in the Morphe runtime.
 *
 * <p>The Boolean type accepts {@link BooleanValue} instances and
 * {@link NullValue} instances according to the runtime's nullability rules.</p>
 */
public final class BooleanType implements IPrimitiveType {

  /**
   * Singleton instance of the Boolean runtime type.
   */
  public static final BooleanType INSTANCE = new BooleanType();

  /**
   * Creates the Boolean runtime type.
   *
   * <p>The type is exposed through {@link #INSTANCE} and cannot be
   * instantiated externally.</p>
   */
  private BooleanType() {}

  /**
   * {@inheritDoc}
   */
  @Override
  public String name() {
    return "Boolean";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public TypeKind kind() {
    return TypeKind.BOOLEAN;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean accepts(IValue value) {
    return value instanceof NullValue || value instanceof BooleanValue;
  }
}