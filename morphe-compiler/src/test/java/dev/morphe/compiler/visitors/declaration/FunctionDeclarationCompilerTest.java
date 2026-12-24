package dev.morphe.compiler.visitors.declaration;

import dev.morphe.ast.declaration.FunctionDeclaration;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FunctionDeclarationCompilerTest {

  private CompilerContext compilerContext;
  private FunctionDeclarationCompiler compiler;
  private BytecodeBuilder builder;
  private SemanticContext semanticContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    semanticContext = new SemanticContext();
    compilerContext = new CompilerContext(builder, semanticContext, new NativeInstructionResolver());
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(compilerContext);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    CompilerDispatch dispatch = new CompilerDispatch(
        astVisitor.expressionVisitor(), astVisitor.statementVisitor(), astVisitor.patternVisitor()
    );
    compilerContext.dispatch(dispatch);
    compiler = new FunctionDeclarationCompiler(typeResolver);
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new FunctionDeclarationCompiler(null));
  }

  @Test
  void shouldCompileMainFunctionDeclarationAndRegisterInProgram() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    BlockStatement body = new BlockStatement(range, List.of());
    FunctionDeclaration declaration = new FunctionDeclaration(range, "main", List.of(), PrimitiveType.VOID, body);
    Symbol functionSymbol = new Symbol("main", SymbolKind.FUNCTION, PrimitiveType.VOID, false);
    semanticContext.symbol(declaration, functionSymbol);
    semanticContext.parameterSymbols(declaration, List.of());
    compiler.compile(declaration, compilerContext);
    BytecodeProgram program = builder.build();
    assertNotNull(program);
    assertEquals(1, program.functionCount());
    assertEquals(0, program.entryFunction());
    assertEquals("main", program.functionAt(0).name());
    assertFalse(program.isEmpty());
  }
}