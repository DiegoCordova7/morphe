package dev.morphe.bytecode.exception.state;

/**
 * Thrown when an entry point function is defined more than once in a program.
 */
public final class EntryFunctionAlreadyDefinedException extends BuilderStateException {

  /**
   * Creates an entry function already defined exception.
   */
  public EntryFunctionAlreadyDefinedException() {
    super("Entry function has already been defined.");
  }
}