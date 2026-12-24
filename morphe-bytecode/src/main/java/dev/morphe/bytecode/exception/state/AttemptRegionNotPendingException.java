package dev.morphe.bytecode.exception.state;

/**
 * Thrown when an attempt region operation targets a region that is not pending.
 */
public final class AttemptRegionNotPendingException extends BuilderStateException {

  /**
   * Creates an attempt region not pending exception.
   */
  public AttemptRegionNotPendingException() {
    super("Attempt region is not pending.");
  }
}