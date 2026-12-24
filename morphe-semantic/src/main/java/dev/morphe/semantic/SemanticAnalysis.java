package dev.morphe.semantic;

import dev.morphe.ast.CompilationUnit;
import dev.morphe.ast.declaration.IDeclaration;
import dev.morphe.semantic.exception.SemanticException;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.natives.INativeFunction;
import dev.morphe.semantic.natives.PrintNativeFunction;
import dev.morphe.semantic.natives.ReadNativeFunction;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;

/**
 * Entry point for semantic analysis of a Morphe compilation unit,
 * providing public APIs and managing semantic context and visitors.
 */
public final class SemanticAnalysis {

  /** The core semantic analyzer coordinating expression, statement, and pattern visitors. */
  private final SemanticAnalyzer analyzer;

  /**
   * Creates a new semantic analysis service.
   */
  public SemanticAnalysis() {
    this.analyzer = new SemanticAnalyzer();
  }

  /**
   * Analyzes the specified compilation unit, validating semantic rules and returning the resulting context.
   *
   * @param compilationUnit the compilation unit to analyze
   * @return the semantic context populated during analysis
   * @throws NullSemanticArgumentException if {@code compilationUnit} is {@code null}
   * @throws SemanticException if a semantic violation is detected
   */
  public SemanticContext analyze(CompilationUnit compilationUnit) {
    if (compilationUnit == null) throw new NullSemanticArgumentException("compilationUnit");
    SemanticContext context = new SemanticContext();
    context.expressionVisitor(analyzer.expressionVisitor());
    context.statementVisitor(analyzer.statementVisitor());
    context.patternVisitor(analyzer.patternVisitor());
    for (IDeclaration declaration : compilationUnit.declarations()) declaration.accept(analyzer, context);
    return context;
  }
}