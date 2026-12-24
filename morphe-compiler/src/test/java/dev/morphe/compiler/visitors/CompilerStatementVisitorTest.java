package dev.morphe.compiler.visitors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompilerStatementVisitorTest {

  private CompilerStatementVisitor visitor;

  @BeforeEach
  void setUp() {
    visitor = new CompilerStatementVisitor();
  }

  @Test
  void shouldCreateValidStatementVisitor() {
    assertNotNull(visitor);
  }
}