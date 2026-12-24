package dev.morphe.semantic.natives;

import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;

import java.util.List;
import java.util.Objects;

/**
 * Represents Morphe's native read functions used for standard input operations.
 *
 * <p>Each read function takes no arguments and returns a specific primitive type
 * corresponding to the desired input format (e.g., string, integer, double, or boolean).</p>
 */
public final class ReadNativeFunction implements INativeFunction {

  /**
   * The name of the native read function.
   */
  private final String name;

  /**
   * The primitive type returned by the read function.
   */
  private final PrimitiveType returnType;

  /**
   * Creates a new native read function with the specified name and return type.
   *
   * @param name the name of the native read function
   * @param returnType the primitive type returned by the read function
   * @throws NullSemanticArgumentException if {@code name} or {@code returnType} is {@code null}
   */
  public ReadNativeFunction(String name, PrimitiveType returnType) {
    if (name == null) throw new NullSemanticArgumentException("name");
    if (returnType == null) throw new NullSemanticArgumentException("returnType");
    this.name = name;
    this.returnType = returnType;
  }

  /**
   * Returns the name of the native function.
   *
   * @return the function name string
   */
  @Override
  public String name() {
    return name;
  }

  /**
   * Returns the function type signature of the read function.
   *
   * @return a function type taking no arguments and returning the configured primitive type
   */
  @Override
  public FunctionType type() {
    return new FunctionType(List.of(), returnType);
  }

  /**
   * Compares this read native function with another object for structural equality.
   *
   * @param object the object to compare
   * @return {@code true} if both read native functions have equal names and return types; {@code false} otherwise
   */
  @Override
  public boolean equals(Object object) {
    if (this == object) return true;
    if (!(object instanceof ReadNativeFunction other)) return false;
    return name.equals(other.name) && returnType.equals(other.returnType);
  }

  /**
   * Returns the hash code of this read native function.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    return Objects.hash(name, returnType);
  }
}