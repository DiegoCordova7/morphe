package dev.morphe.compiler.type;

import dev.morphe.ast.type.*;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.type.*;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.*;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompilerTypeResolverTest {

  private CompilerTypeResolver resolver;

  @BeforeEach
  void setUp() {
    SemanticContext semanticContext = new SemanticContext();
    BytecodeBuilder builder = new BytecodeBuilder();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    CompilerContext context = new CompilerContext(builder, semanticContext, nativeInstructions);
    resolver = new CompilerTypeResolver(context);
  }

  @Test
  void shouldRejectNullCompilerContext() {
    assertThrows(NullCompilerTypeContextException.class, () -> new CompilerTypeResolver(null));
  }

  @Test
  void shouldRejectNullAstType() {
    assertThrows(NullASTTypeException.class, () -> resolver.resolve(null));
  }

  @Test
  void shouldResolvePrimitiveType() {
    PrimitiveType astType = PrimitiveType.INTEGER;
    IBytecodeType bytecodeType = resolver.resolve(astType);
    assertEquals(PrimitiveBytecodeType.INTEGER, bytecodeType);
  }

  @Test
  void shouldRejectNullTypeRepresentation() {
    NullType astType = NullType.NULL;
    assertThrows(NullTypeRepresentationException.class, () -> resolver.resolve(astType));
  }

  @Test
  void shouldResolveArrayType() {
    ArrayType astType = new ArrayType(PrimitiveType.STRING);
    IBytecodeType bytecodeType = resolver.resolve(astType);
    assertInstanceOf(ArrayBytecodeType.class, bytecodeType);
    assertEquals(PrimitiveBytecodeType.STRING, ((ArrayBytecodeType) bytecodeType).elementType());
  }

  @Test
  void shouldResolveCompositeType() {
    CompositeType astType = new CompositeType("Point", List.of(
        new CompositeType.CompositeField("x", PrimitiveType.INTEGER)
    ));
    IBytecodeType bytecodeType = resolver.resolve(astType);
    assertInstanceOf(CompositeBytecodeType.class, bytecodeType);
    assertEquals("Point", ((CompositeBytecodeType) bytecodeType).name());
    assertEquals(1, ((CompositeBytecodeType) bytecodeType).fields().size());
  }
}