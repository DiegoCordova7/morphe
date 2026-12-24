package dev.morphe.bytecode.exception.state;

/**
 * Thrown when attempting to build a program while unresolved attempt regions remain.
 */
public final class UnresolvedAttemptRegionsException extends BuilderStateException {

  /**
   * Creates an unresolved attempt regions exception.
   */
  public UnresolvedAttemptRegionsException() {
    super("There are unresolved attempt regions.");
  }
}