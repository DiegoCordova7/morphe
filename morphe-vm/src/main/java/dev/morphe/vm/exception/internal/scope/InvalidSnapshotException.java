package dev.morphe.vm.exception.internal.scope;

/**
 * Thrown when a scope snapshot structure does not match the expected
 * scope chain hierarchy during restoration.
 */
public final class InvalidSnapshotException extends ScopeException {

  /**
   * Creates an exception indicating an invalid scope snapshot structure.
   *
   * @param message the detail message format
   * @param args the arguments referenced in the message
   */
  public InvalidSnapshotException(String message, Object... args) {
    super(message, args);
  }
}