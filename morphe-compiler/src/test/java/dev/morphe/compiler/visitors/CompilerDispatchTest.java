package dev.morphe.compiler.visitors;

import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.exception.visitor.NullPatternVisitorException;
import dev.morphe.compiler.exception.visitor.NullStatementVisitorException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompilerDispatchTest {

  private CompilerExpressionVisitor expressionVisitor;
  private CompilerStatementVisitor statementVisitor;
  private CompilerPatternVisitor patternVisitor;

  @BeforeEach
  void setUp() {
    BytecodeBuilder builder = new BytecodeBuilder();
    SemanticContext semanticContext = new SemanticContext();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    CompilerContext context = new CompilerContext(builder, semanticContext, nativeInstructions);
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(context);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    expressionVisitor = astVisitor.expressionVisitor();
    statementVisitor = astVisitor.statementVisitor();
    patternVisitor = astVisitor.patternVisitor();
  }

  @Test
  void shouldCreateValidCompilerDispatchAndExposeVisitors() {
    CompilerDispatch dispatch = new CompilerDispatch(expressionVisitor, statementVisitor, patternVisitor);
    assertEquals(expressionVisitor, dispatch.expressions());
    assertEquals(statementVisitor, dispatch.statements());
    assertEquals(patternVisitor, dispatch.patterns());
  }

  @Test
  void shouldRejectNullExpressionVisitor() {
    assertThrows(NullExpressionVisitorException.class, () -> new CompilerDispatch(null, statementVisitor, patternVisitor));
  }

  @Test
  void shouldRejectNullStatementVisitor() {
    assertThrows(NullStatementVisitorException.class, () -> new CompilerDispatch(expressionVisitor, null, patternVisitor));
  }

  @Test
  void shouldRejectNullPatternVisitor() {
    assertThrows(NullPatternVisitorException.class, () -> new CompilerDispatch(expressionVisitor, statementVisitor, null));
  }
}