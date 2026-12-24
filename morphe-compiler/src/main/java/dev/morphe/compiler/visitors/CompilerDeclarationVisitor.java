package dev.morphe.compiler.visitors;

import dev.morphe.ast.declaration.*;
import dev.morphe.ast.visitor.IDeclarationVisitor;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.declaration.*;

/**
 * Visits abstract syntax tree (AST) declaration nodes and dispatches them
 * to their respective declaration compilers during bytecode generation.
 */
public final class CompilerDeclarationVisitor implements IDeclarationVisitor<CompilerContext> {

  /**
   * The compiler responsible for processing composite type declarations.
   */
  private final CompositeDeclarationCompiler compositeDeclaration;

  /**
   * The compiler responsible for processing function declarations.
   */
  private final FunctionDeclarationCompiler functionDeclaration;

  /**
   * The compiler responsible for processing trait type declarations.
   */
  private final TraitDeclarationCompiler traitDeclaration;

  /**
   * Creates a new compiler declaration visitor with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used by declaration compilers
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompilerDeclarationVisitor(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.compositeDeclaration = new CompositeDeclarationCompiler(typeResolver);
    this.functionDeclaration = new FunctionDeclarationCompiler(typeResolver);
    this.traitDeclaration = new TraitDeclarationCompiler(typeResolver);
  }

  /**
   * Visits a composite type declaration node.
   *
   * @param declaration the composite declaration to visit
   * @param context the global compiler context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositeDeclaration declaration, CompilerContext context) {
    return compositeDeclaration.compile(declaration, context);
  }

  /**
   * Visits a function declaration node.
   *
   * @param declaration the function declaration to visit
   * @param context the global compiler context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FunctionDeclaration declaration, CompilerContext context) {
    return functionDeclaration.compile(declaration, context);
  }

  /**
   * Visits a trait type declaration node.
   *
   * @param declaration the trait declaration to visit
   * @param context the global compiler context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(TraitDeclaration declaration, CompilerContext context) {
    return traitDeclaration.compile(declaration, context);
  }
}