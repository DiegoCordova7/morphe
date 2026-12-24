package dev.morphe.compiler;

import dev.morphe.ast.CompilationUnit;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.bytecode.exception.state.NoEntryFunctionDefinedException;
import dev.morphe.compiler.exception.NullCompilationUnitException;
import dev.morphe.compiler.exception.NullSemanticContextException;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompilerTest {

  private SemanticContext semanticContext;
  private CompilationUnit emptyCompilationUnit;

  @BeforeEach
  void setUp() {
    semanticContext = new SemanticContext();
    emptyCompilationUnit = new CompilationUnit(List.of(), new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 1)));
  }

  @Test
  void shouldRejectNullCompilationUnit() {
    assertThrows(NullCompilationUnitException.class, () -> new Compiler(null, semanticContext));
  }

  @Test
  void shouldRejectNullSemanticContext() {
    assertThrows(NullSemanticContextException.class, () -> new Compiler(emptyCompilationUnit, null));
  }

  @Test
  void shouldThrowWhenNoEntryFunctionDefined() {
    Compiler compiler = new Compiler(emptyCompilationUnit, semanticContext);
    assertThrows(NoEntryFunctionDefinedException.class, compiler::compile);
  }
}