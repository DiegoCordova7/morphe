package dev.morphe.semantic.natives;

import dev.morphe.ast.type.AnyType;
import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.PrimitiveType;

import java.util.List;

/**
 * Represents Morphe's native {@code print} function.
 *
 * <p>The function accepts exactly one argument of any value type and
 * produces no value.</p>
 */
public final class PrintNativeFunction implements INativeFunction {

  /**
   * Returns the name of the native function.
   *
   * @return the string {@code "print"}
   */
  @Override
  public String name() {
    return "print";
  }

  /**
   * Returns the function type signature of the print function.
   *
   * @return a function type accepting one argument of type {@code Any} and returning {@code Void}
   */
  @Override
  public FunctionType type() {
    return new FunctionType(List.of(AnyType.ANY), PrimitiveType.VOID);
  }

  /**
   * Compares this print native function with another object for structural equality.
   *
   * @param object the object to compare
   * @return {@code true} if both objects are instances of {@code PrintNativeFunction}; {@code false} otherwise
   */
  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    return object instanceof PrintNativeFunction;
  }

  /**
   * Returns the hash code of this print native function.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    return PrintNativeFunction.class.hashCode();
  }
}