package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.declaration.Parameter;
import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs semantic analysis of lambda expressions in Morphe programs.
 *
 * <p>A lambda expression defines an anonymous function with parameters and a body.
 * This analyzer enters a new function lexical scope, resolves and registers each
 * parameter symbol, analyzes the lambda body expression to determine its return type,
 * and constructs and returns the corresponding {@link FunctionType}.
 * </p>
 */
public final class LambdaExpressionAnalyzer {

  /** The expression visitor used to analyze the lambda body expression. */
  private final SemanticExpressionVisitor visitor;

  /**
   * Creates a new lambda expression analyzer using the specified expression visitor.
   *
   * @param visitor the visitor used to analyze the lambda body expression
   * @throws NullSemanticArgumentException if {@code visitor} is {@code null}
   */
  public LambdaExpressionAnalyzer(SemanticExpressionVisitor visitor) {
    if (visitor == null) throw new NullSemanticArgumentException("visitor");
    this.visitor = visitor;
  }

  /**
   * Analyzes a lambda expression within the given semantic context.
   *
   * @param expression the lambda expression being analyzed
   * @param context the shared semantic analysis context
   * @return the constructed {@link FunctionType} representing the lambda signature
   * @throws NullSemanticArgumentException if {@code expression} or {@code context} is {@code null}
   */
  public IASTType analyze(LambdaExpression expression, SemanticContext context) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    if (context == null) throw new NullSemanticArgumentException("context");
    List<IASTType> parameterTypes = expression.parameters()
        .stream()
        .map(Parameter::type)
        .toList();
    context.symbols().enterScope(ScopeKind.FUNCTION);
    try {
      List<Symbol> parameterSymbols = new ArrayList<>();
      for (Parameter parameter : expression.parameters()) {
        IASTType semanticParameterType = context.resolver().resolve(parameter.type());
        Symbol symbol = new Symbol(parameter.name(), SymbolKind.PARAMETER, semanticParameterType, false);
        context.symbols().define(symbol);
        parameterSymbols.add(symbol);
      }
      context.parameterSymbols(expression, parameterSymbols);
      IASTType bodyType = expression.body().accept(visitor, context).type();
      return new FunctionType(parameterTypes, bodyType);
    } finally {
      context.symbols().exitScope();
    }
  }
}