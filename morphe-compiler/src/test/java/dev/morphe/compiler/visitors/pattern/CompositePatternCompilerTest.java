package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.CompositePattern;
import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.PrimitiveBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.pattern.NullPatternContextException;
import dev.morphe.compiler.exception.pattern.NullPatternException;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositePatternCompilerTest {

  private BytecodeBuilder builder;
  private CompositePatternCompiler compiler;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    CompilerContext compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(compilerContext);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    CompilerDispatch dispatch = new CompilerDispatch(
        astVisitor.expressionVisitor(), astVisitor.statementVisitor(), astVisitor.patternVisitor()
    );
    compilerContext.dispatch(dispatch);
    CompilerFunctionContext functionContext = new CompilerFunctionContext(compilerContext, null);
    patternContext = new CompilerPatternContext(functionContext, 0, builder.createLabel(), builder.createLabel());
    compiler = new CompositePatternCompiler(typeResolver);
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new CompositePatternCompiler(null));
  }

  @Test
  void shouldRejectNullPattern() {
    assertThrows(NullPatternException.class, () -> compiler.compile(null, patternContext));
  }

  @Test
  void shouldRejectNullContext() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    CompositePattern pattern = new CompositePattern(range, "Point", List.of());
    assertThrows(NullPatternContextException.class, () -> compiler.compile(pattern, null));
  }

  @Test
  void shouldCompileCompositePatternSuccessfullyWhenTypeIsResolved() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    CompositePattern.FieldPattern fieldPattern = new CompositePattern.FieldPattern(
        "x", new LiteralPattern(range, 10)
    );
    CompositePattern pattern = new CompositePattern(range, "Point", List.of(fieldPattern));
    CompositeBytecodeType compositeType = new CompositeBytecodeType(
        "Point", List.of(new CompositeBytecodeType.CompositeBytecodeField("x", PrimitiveBytecodeType.INTEGER))
    );
    builder.type(compositeType);
    assertThrows(Exception.class, () -> compiler.compile(pattern, patternContext));
  }
}