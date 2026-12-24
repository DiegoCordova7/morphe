package dev.morphe.bytecode.exception.state;

/**
 * Thrown when attempting to build a program while unresolved functions remain.
 */
public final class UnresolvedFunctionsException extends BuilderStateException {

  /**
   * Creates an unresolved functions exception.
   */
  public UnresolvedFunctionsException() {
    super("Cannot build program: there are unresolved functions.");
  }
}