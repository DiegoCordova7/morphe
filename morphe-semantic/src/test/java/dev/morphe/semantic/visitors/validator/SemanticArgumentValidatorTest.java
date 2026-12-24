package dev.morphe.semantic.visitors.validator;

import dev.morphe.ast.IASTNode;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SemanticArgumentValidatorTest {

  @Test
  void shouldPassValidationWhenArgumentsAreNotNull() {
    IASTNode mockNode = () -> null;
    SemanticContext mockContext = new SemanticContext();
    assertDoesNotThrow(() -> SemanticArgumentValidator.validateArguments(mockNode, "node", mockContext));
  }

  @Test
  void shouldRejectNullNode() {
    SemanticContext mockContext = new SemanticContext();
    NullSemanticArgumentException exception = assertThrows(
        NullSemanticArgumentException.class,
        () -> SemanticArgumentValidator.validateArguments(null, "expression", mockContext)
    );
    assertTrue(exception.getMessage().contains("expression"));
  }

  @Test
  void shouldRejectNullContext() {
    IASTNode mockNode = () -> null;
    NullSemanticArgumentException exception = assertThrows(
        NullSemanticArgumentException.class,
        () -> SemanticArgumentValidator.validateArguments(mockNode, "node", null)
    );
    assertTrue(exception.getMessage().contains("context"));
  }
}