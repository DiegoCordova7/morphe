package dev.morphe.bytecode.exception.state;

/**
 * Thrown when attempting to mark a label that has already been marked.
 */
public final class LabelAlreadyMarkedException extends BuilderStateException {

  /**
   * Creates a label already marked exception.
   */
  public LabelAlreadyMarkedException() {
    super("Label has already been marked.");
  }
}