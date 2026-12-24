package dev.morphe.bytecode.exception.state;

/**
 * Thrown when a function entry point label has not been marked.
 */
public final class FunctionEntryPointNotMarkedException extends BuilderStateException {

  /**
   * Creates a function entry point not marked exception.
   */
  public FunctionEntryPointNotMarkedException() {
    super("Function entry point label was never marked.");
  }
}