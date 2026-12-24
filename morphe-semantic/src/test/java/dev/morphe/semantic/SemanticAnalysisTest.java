package dev.morphe.semantic;

import dev.morphe.ast.CompilationUnit;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SemanticAnalysisTest {

  private SemanticAnalysis semanticAnalysis;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    semanticAnalysis = new SemanticAnalysis();
    dummyRange = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
  }

  @Test
  void nullCompilationUnitThrowsException() {
    assertThrows(NullSemanticArgumentException.class, () -> semanticAnalysis.analyze(null));
  }

  @Test
  void succeedsWithEmptyCompilationUnit() {
    CompilationUnit compilationUnit = new CompilationUnit(List.of(), dummyRange);
    SemanticContext context = semanticAnalysis.analyze(compilationUnit);
    assertNotNull(context);
    assertNotNull(context.expressionVisitor());
    assertNotNull(context.statementVisitor());
    assertNotNull(context.patternVisitor());
  }
}