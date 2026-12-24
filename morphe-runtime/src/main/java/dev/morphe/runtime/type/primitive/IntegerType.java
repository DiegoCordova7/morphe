package dev.morphe.runtime.type.primitive;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.primitive.NullValue;
import dev.morphe.runtime.value.primitive.numeric.IntegerValue;

/**
 * Represents the Integer primitive type in the Morphe runtime.
 *
 * <p>The Integer type accepts {@link IntegerValue} instances and
 * {@link NullValue} instances according to the runtime's nullability rules.</p>
 */
public final class IntegerType implements IPrimitiveType {

  /**
   * Singleton instance of the Integer runtime type.
   */
  public static final IntegerType INSTANCE = new IntegerType();

  /**
   * Creates the Integer runtime type.
   *
   * <p>The type is exposed through {@link #INSTANCE} and cannot be
   * instantiated externally.</p>
   */
  private IntegerType() {}

  /**
   * {@inheritDoc}
   */
  @Override
  public String name() {
    return "Integer";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public TypeKind kind() {
    return TypeKind.INTEGER;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean accepts(IValue value) {
    return value instanceof NullValue || value instanceof IntegerValue;
  }
}