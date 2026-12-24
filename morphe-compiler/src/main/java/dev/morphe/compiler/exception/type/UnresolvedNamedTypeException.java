package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that a named AST type failed to resolve during type checking.
 */
public final class UnresolvedNamedTypeException extends CompilerTypeException {

  /**
   * Constructs a new unresolved named type exception for the specified type name.
   *
   * @param typeName the name of the unresolved type
   */
  public UnresolvedNamedTypeException(String typeName) {
    super("Named type was not resolved: %s", typeName);
  }
}