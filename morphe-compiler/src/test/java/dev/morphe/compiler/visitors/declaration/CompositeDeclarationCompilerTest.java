package dev.morphe.compiler.visitors.declaration;

import dev.morphe.ast.declaration.CompositeDeclaration;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompositeDeclarationCompilerTest {

  private CompilerContext compilerContext;
  private CompositeDeclarationCompiler compiler;
  private BytecodeBuilder builder;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    compiler = new CompositeDeclarationCompiler(new CompilerTypeResolver(compilerContext));
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new CompositeDeclarationCompiler(null));
  }

  @Test
  void shouldCompileCompositeDeclarationAndRegisterCorrectFieldsAndName() {
    CompositeType.CompositeField field = new CompositeType.CompositeField("id", PrimitiveType.INTEGER);
    CompositeDeclaration declaration = new CompositeDeclaration(
        new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2)),
        "UserEntity",
        List.of(field)
    );
    compiler.compile(declaration, compilerContext);
    Label entryLabel = builder.createLabel();
    builder.mark(entryLabel);
    FunctionBytecodeType fnType = new FunctionBytecodeType(List.of(), VoidBytecodeType.INSTANCE);
    int fnIndex = builder.function("main", fnType, entryLabel);
    builder.completeFunction(fnIndex, List.of());
    builder.entryFunction(fnIndex);
    BytecodeProgram program = builder.build();
    assertNotNull(program);
    CompositeBytecodeType compositeType = program.types().stream()
        .filter(t -> t instanceof CompositeBytecodeType)
        .map(t -> (CompositeBytecodeType) t)
        .filter(t -> t.name().equals("UserEntity"))
        .findFirst()
        .orElse(null);
    assertNotNull(compositeType);
    assertEquals("UserEntity", compositeType.name());
    assertEquals(1, compositeType.fields().size());
    assertEquals("id", compositeType.fields().get(0).name());
  }
}