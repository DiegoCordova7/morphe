package dev.morphe.compiler.constant;

import dev.morphe.bytecode.constants.*;
import dev.morphe.compiler.exception.resolution.UnsupportedLiteralException;

/**
 * Resolves literal Java objects into their corresponding bytecode constant representation.
 */
public final class CompilerConstantResolver {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private CompilerConstantResolver() {}

  /**
   * Resolves the given literal value object into an {@link IConstant}.
   *
   * @param value the literal value object to resolve
   * @return the corresponding bytecode constant instance
   * @throws UnsupportedLiteralException if the provided value type is unsupported
   */
  public static IConstant resolve(Object value) {
    if (value instanceof Integer integer) return new IntegerConstant(integer);
    if (value instanceof Double doubleValue) return new DoubleConstant(doubleValue);
    if (value instanceof Boolean booleanValue) return new BooleanConstant(booleanValue);
    if (value instanceof String string) return new StringConstant(string);
    throw new UnsupportedLiteralException(value);
  }
}