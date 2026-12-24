package dev.morphe.compiler;

import dev.morphe.ast.CompilationUnit;
import dev.morphe.ast.declaration.IDeclaration;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.NullCompilationUnitException;
import dev.morphe.compiler.exception.NullSemanticContextException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.visitors.context.SemanticContext;

/**
 * Orchestrates the compilation phase of the Morphe pipeline, translating an AST
 * {@link CompilationUnit} into an executable {@link BytecodeProgram}.
 */
public final class Compiler {

  /**
   * The AST compilation unit to compile.
   */
  private final CompilationUnit compilationUnit;

  /**
   * The semantic context resulting from semantic analysis.
   */
  private final SemanticContext semanticContext;

  /**
   * Creates a new compiler instance for the specified compilation unit and semantic context.
   *
   * @param compilationUnit the AST compilation unit to compile
   * @param semanticContext the semantic context resulting from semantic analysis
   * @throws NullCompilationUnitException if {@code compilationUnit} is {@code null}
   * @throws NullSemanticContextException if {@code semanticContext} is {@code null}
   */
  public Compiler(CompilationUnit compilationUnit, SemanticContext semanticContext) {
    if (compilationUnit == null) throw new NullCompilationUnitException();
    if (semanticContext == null) throw new NullSemanticContextException();
    this.compilationUnit = compilationUnit;
    this.semanticContext = semanticContext;
  }

  /**
   * Compiles the AST declarations into a fully formed bytecode program.
   *
   * @return the compiled bytecode program
   */
  public BytecodeProgram compile() {
    BytecodeBuilder builder = new BytecodeBuilder();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    CompilerContext context = new CompilerContext(builder, semanticContext, nativeInstructions);
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(context);
    CompilerASTVisitor visitor = new CompilerASTVisitor(typeResolver);
    CompilerDispatch dispatch = new CompilerDispatch(
        visitor.expressionVisitor(), visitor.statementVisitor(), visitor.patternVisitor()
    );
    context.dispatch(dispatch);
    for (IDeclaration declaration : compilationUnit.declarations()) declaration.accept(visitor, context);
    return builder.build();
  }
}