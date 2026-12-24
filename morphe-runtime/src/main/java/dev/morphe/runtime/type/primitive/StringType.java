package dev.morphe.runtime.type.primitive;

import dev.morphe.runtime.kind.TypeKind;
import dev.morphe.runtime.value.IValue;
import dev.morphe.runtime.value.primitive.NullValue;
import dev.morphe.runtime.value.primitive.StringValue;

/**
 * Represents the String primitive type in the Morphe runtime.
 *
 * <p>The String type accepts {@link StringValue} instances and
 * {@link NullValue} instances according to the runtime's nullability rules.</p>
 */
public final class StringType implements IPrimitiveType {

  /**
   * Singleton instance of the String runtime type.
   */
  public static final StringType INSTANCE = new StringType();

  /**
   * Creates the String runtime type.
   *
   * <p>The type is exposed through {@link #INSTANCE} and cannot be
   * instantiated externally.</p>
   */
  private StringType() {}

  /**
   * {@inheritDoc}
   */
  @Override
  public String name() {
    return "String";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public TypeKind kind() {
    return TypeKind.STRING;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean accepts(IValue value) {
    return value instanceof NullValue || value instanceof StringValue;
  }
}