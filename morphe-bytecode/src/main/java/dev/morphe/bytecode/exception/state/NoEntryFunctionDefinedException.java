package dev.morphe.bytecode.exception.state;

/**
 * Thrown when attempting to build a program without defining an entry function.
 */
public final class NoEntryFunctionDefinedException extends BuilderStateException {

  /**
   * Creates a no entry function defined exception.
   */
  public NoEntryFunctionDefinedException() {
    super("No entry function has been defined.");
  }
}