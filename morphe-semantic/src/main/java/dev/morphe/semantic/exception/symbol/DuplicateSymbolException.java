package dev.morphe.semantic.exception.symbol;

/**
 * Thrown when attempting to define a symbol that already exists
 * in the current lexical scope.
 */
public final class DuplicateSymbolException extends SymbolResolutionException {

  /**
   * Creates an exception for a duplicate symbol definition.
   * @param name the name of the duplicated symbol
   */
  public DuplicateSymbolException(String name) {
    super("Symbol '" + name + "' is already defined in this scope.");
  }
}