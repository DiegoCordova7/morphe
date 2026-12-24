package dev.morphe.runtime.type.primitive;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.primitive.NullValue;
import dev.morphe.runtime.value.primitive.numeric.DoubleValue;

/**
 * Represents the Double primitive type in the Morphe runtime.
 *
 * <p>The Double type accepts {@link DoubleValue} instances and
 * {@link NullValue} instances according to the runtime's nullability rules.</p>
 */
public final class DoubleType implements IPrimitiveType {

  /**
   * Singleton instance of the Double runtime type.
   */
  public static final DoubleType INSTANCE = new DoubleType();

  /**
   * Creates the Double runtime type.
   *
   * <p>The type is exposed through {@link #INSTANCE} and cannot be
   * instantiated externally.</p>
   */
  private DoubleType() {}

  /**
   * {@inheritDoc}
   */
  @Override
  public String name() {
    return "Double";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public TypeKind kind() {
    return TypeKind.DOUBLE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean accepts(IValue value) {
    return value instanceof NullValue || value instanceof DoubleValue;
  }
}