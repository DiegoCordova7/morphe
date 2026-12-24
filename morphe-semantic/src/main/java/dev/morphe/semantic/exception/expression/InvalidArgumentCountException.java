package dev.morphe.semantic.exception.expression;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Exception thrown when a function call receives a different number of arguments than expected.
 */
public final class InvalidArgumentCountException extends SemanticException {

  /**
   * Creates a new invalid argument count exception with the specified expected and actual counts.
   *
   * @param expected the expected number of arguments
   * @param actual the actual number of arguments provided
   */
  public InvalidArgumentCountException(int expected, int actual) {
    super("Function expects " + expected + " arguments, but " + actual + " were provided");
  }
}