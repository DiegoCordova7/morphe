package dev.morphe.semantic.visitors.declaration;

import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FunctionDeclarationAnalyzerTest {

  @Test
  void constructorThrowsExceptionWhenStatementVisitorIsNull() {
    assertThrows(NullSemanticArgumentException.class, () -> new FunctionDeclarationAnalyzer(null));
  }

  @Test
  void constructorSucceedsWithValidStatementVisitor() {
    SemanticExpressionVisitor expressionVisitor = new SemanticExpressionVisitor();
    SemanticStatementVisitor statementVisitor = new SemanticStatementVisitor(expressionVisitor);
    FunctionDeclarationAnalyzer analyzer = new FunctionDeclarationAnalyzer(statementVisitor);
    assertNotNull(analyzer);
  }
}