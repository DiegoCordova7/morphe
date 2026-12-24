package dev.morphe.runtime.exception.argument;

/**
 * Thrown when a snapshot's variable count does not match the expected
 * closure environment size during restoration.
 */
public final class InvalidSnapshotVariableCountException extends ArgumentException {

  /**
   * Creates a new exception for a snapshot variable count mismatch.
   *
   * @param expected the expected number of variables
   * @param actual the actual number of variables in the snapshot
   */
  public InvalidSnapshotVariableCountException(int expected, int actual) {
    super("Expected " + expected + " captured variables in snapshot, but found " + actual);
  }
}