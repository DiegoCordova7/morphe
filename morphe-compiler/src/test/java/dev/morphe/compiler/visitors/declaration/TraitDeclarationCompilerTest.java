package dev.morphe.compiler.visitors.declaration;

import dev.morphe.ast.declaration.TraitDeclaration;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.ast.type.TraitType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.TraitBytecodeType;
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

class TraitDeclarationCompilerTest {

  private CompilerContext compilerContext;
  private TraitDeclarationCompiler compiler;
  private BytecodeBuilder builder;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    compiler = new TraitDeclarationCompiler(new CompilerTypeResolver(compilerContext));
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new TraitDeclarationCompiler(null));
  }

  @Test
  void shouldCompileTraitDeclarationAndRegisterInProgram() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    TraitType.TraitField field = new TraitType.TraitField("value", PrimitiveType.INTEGER);
    TraitDeclaration declaration = new TraitDeclaration(range, "Printable", List.of(field));
    compiler.compile(declaration, compilerContext);
    Label entryLabel = builder.createLabel();
    builder.mark(entryLabel);
    FunctionBytecodeType fnType = new FunctionBytecodeType(List.of(), VoidBytecodeType.INSTANCE);
    int fnIndex = builder.function("main", fnType, entryLabel);
    builder.completeFunction(fnIndex, List.of());
    builder.entryFunction(fnIndex);
    BytecodeProgram program = builder.build();
    assertNotNull(program);
    TraitBytecodeType traitType = program.types().stream()
        .filter(t -> t instanceof TraitBytecodeType)
        .map(t -> (TraitBytecodeType) t)
        .filter(t -> t.name().equals("Printable"))
        .findFirst()
        .orElse(null);
    assertNotNull(traitType);
    assertEquals("Printable", traitType.name());
    assertEquals(1, traitType.fields().size());
    assertEquals("value", traitType.fields().get(0).name());
  }
}