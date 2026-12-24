package dev.morphe.compiler.visitors;

import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompilerASTVisitorTest {

  private CompilerTypeResolver typeResolver;

  @BeforeEach
  void setUp() {
    BytecodeBuilder builder = new BytecodeBuilder();
    SemanticContext semanticContext = new SemanticContext();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    CompilerContext context = new CompilerContext(builder, semanticContext, nativeInstructions);
    typeResolver = new CompilerTypeResolver(context);
  }

  @Test
  void shouldCreateValidAstVisitorAndExposeSubVisitors() {
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    assertNotNull(astVisitor);
    assertNotNull(astVisitor.patternVisitor());
    assertNotNull(astVisitor.expressionVisitor());
    assertNotNull(astVisitor.statementVisitor());
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new CompilerASTVisitor(null));
  }
}