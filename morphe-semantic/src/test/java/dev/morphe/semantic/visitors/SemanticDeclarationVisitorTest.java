package dev.morphe.semantic.visitors;

import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SemanticDeclarationVisitorTest {

  @Test
  void constructorThrowsExceptionWhenStatementVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () ->
        new SemanticDeclarationVisitor(null)
    );
  }
}