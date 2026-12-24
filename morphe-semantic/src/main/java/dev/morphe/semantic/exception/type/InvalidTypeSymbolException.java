package dev.morphe.semantic.exception.type;

/**
 * Exception thrown when a resolved symbol is referenced as a type but is not a valid type symbol.
 */
public final class InvalidTypeSymbolException extends TypeResolutionException {

  /**
   * Creates a new invalid type symbol exception for the specified symbol name.
   *
   * @param name the name of the symbol that is not a type
   */
  public InvalidTypeSymbolException(String name) {
    super("Symbol '" + name + "' is not a type");
  }
}