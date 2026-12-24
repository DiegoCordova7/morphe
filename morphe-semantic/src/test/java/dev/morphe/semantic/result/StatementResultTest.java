package dev.morphe.semantic.result;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatementResultTest {

  @Test
  void createsResultWithTrueAlwaysReturns() {
    StatementResult result = new StatementResult(true);
    assertTrue(result.alwaysReturns());
  }

  @Test
  void createsResultWithFalseAlwaysReturns() {
    StatementResult result = new StatementResult(false);
    assertFalse(result.alwaysReturns());
  }
}