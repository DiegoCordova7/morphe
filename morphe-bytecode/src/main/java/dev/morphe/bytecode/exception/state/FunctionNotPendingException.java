package dev.morphe.bytecode.exception.state;

/**
 * Thrown when an operation targets a function that is not pending.
 */
public final class FunctionNotPendingException extends BuilderStateException {

  /**
   * Creates a function not pending exception.
   */
  public FunctionNotPendingException() {
    super("Function is not pending.");
  }
}