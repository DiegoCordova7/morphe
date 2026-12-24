package dev.morphe.bytecode.exception.state;

/**
 * Thrown when a label was referenced by an instruction but never marked.
 */
public final class UnmarkedLabelException extends BuilderStateException {

  /**
   * Creates an unmarked label exception.
   */
  public UnmarkedLabelException() {
    super("Label was referenced but never marked.");
  }
}