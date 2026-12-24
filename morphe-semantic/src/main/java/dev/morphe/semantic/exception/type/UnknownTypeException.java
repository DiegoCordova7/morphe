package dev.morphe.semantic.exception.type;

/**
 * Exception thrown when a type reference cannot be resolved because the type is unknown.
 */
public final class UnknownTypeException extends TypeResolutionException {

  /**
   * Creates a new unknown type exception for the specified type name.
   *
   * @param name the name of the unknown type
   */
  public UnknownTypeException(String name) {
    super("Unknown type '" + name + "'");
  }
}