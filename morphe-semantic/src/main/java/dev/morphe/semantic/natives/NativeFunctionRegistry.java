package dev.morphe.semantic.natives;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.natives.NativeFunctionAlreadyRegisteredException;
import dev.morphe.semantic.exception.natives.UnknownNativeFunctionException;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Registry of native functions available to Morphe programs,
 * managing function registration, default sets, and name resolution.
 */
public final class NativeFunctionRegistry {

  /**
   * The mapping of native function names to their corresponding implementations.
   */
  private final Map<String, INativeFunction> functions;

  /**
   * Creates a new, empty native function registry.
   */
  public NativeFunctionRegistry() {
    this.functions = new HashMap<>();
  }

  /**
   * Registers a native function.
   *
   * @param function the native function to register
   * @throws NullSemanticArgumentException if {@code function} is {@code null}
   * @throws NativeFunctionAlreadyRegisteredException if another function with the same name is already registered
   */
  public void register(INativeFunction function) {
    if (function == null) throw new NullSemanticArgumentException("function");
    if (functions.putIfAbsent(function.name(), function) != null) {
      throw new NativeFunctionAlreadyRegisteredException(function.name());
    }
  }

  /**
   * Creates and returns a registry populated with default native functions.
   *
   * @return a new native function registry containing default built-in functions
   */
  public static NativeFunctionRegistry defaults() {
    NativeFunctionRegistry registry = new NativeFunctionRegistry();
    registry.register(new PrintNativeFunction());
    registry.register(new ReadNativeFunction("readString", PrimitiveType.STRING));
    registry.register(new ReadNativeFunction("readInteger", PrimitiveType.INTEGER));
    registry.register(new ReadNativeFunction("readDouble", PrimitiveType.DOUBLE));
    registry.register(new ReadNativeFunction("readBoolean", PrimitiveType.BOOLEAN));
    return registry;
  }

  /**
   * Returns the native function with the specified name.
   *
   * @param name the native function name
   * @return the registered native function
   * @throws NullSemanticArgumentException if {@code name} is {@code null}
   * @throws UnknownNativeFunctionException if no function is registered with the specified name
   */
  public INativeFunction resolve(String name) {
    if (name == null) throw new NullSemanticArgumentException("name");
    INativeFunction function = functions.get(name);
    if (function == null) throw new UnknownNativeFunctionException(name);
    return function;
  }

  /**
   * Determines whether a native function with the specified name exists.
   *
   * @param name the native function name
   * @return {@code true} if the function is registered; {@code false} otherwise
   * @throws NullSemanticArgumentException if {@code name} is {@code null}
   */
  public boolean contains(String name) {
    if (name == null) throw new NullSemanticArgumentException("name");
    return functions.containsKey(name);
  }

  /**
   * Returns an unmodifiable collection of all registered native functions.
   *
   * @return a collection of registered native functions
   */
  public Collection<INativeFunction> functions() {
    return Collections.unmodifiableCollection(functions.values());
  }
}