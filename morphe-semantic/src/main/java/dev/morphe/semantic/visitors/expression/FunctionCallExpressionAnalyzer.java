package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.FunctionCallExpression;
import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.IncompatibleArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArgumentCountException;
import dev.morphe.semantic.exception.expression.InvalidFunctionCallException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

/**
 * Performs semantic analysis of function call expressions in Morphe programs.
 *
 * <p>A function call expression invokes a target function with a list of argument
 * expressions. This analyzer resolves the target function symbol, verifies that its
 * type is a valid function signature, checks that the number of provided arguments
 * matches the parameter count, validates type compatibility for each argument, and
 * returns the function's declared return type.</p>
 */
public final class FunctionCallExpressionAnalyzer {

  /** The expression visitor used to analyze the function expression and its arguments. */
  private final SemanticExpressionVisitor visitor;

  /**
   * Creates a new function call expression analyzer using the specified expression visitor.
   *
   * @param visitor the visitor used to analyze the function expression and its arguments
   * @throws NullSemanticArgumentException if {@code visitor} is {@code null}
   */
  public FunctionCallExpressionAnalyzer(SemanticExpressionVisitor visitor) {
    if (visitor == null) throw new NullSemanticArgumentException("visitor");
    this.visitor = visitor;
  }

  /**
   * Analyzes a function call expression within the given semantic context.
   *
   * @param expression the function call expression being analyzed
   * @param context the shared semantic analysis context
   * @return the resolved return type of the function call
   * @throws NullSemanticArgumentException if {@code expression} or {@code context} is {@code null}
   * @throws InvalidFunctionCallException if the target expression does not resolve to a function type
   * @throws InvalidArgumentCountException if the number of arguments does not match the parameter count
   * @throws IncompatibleArgumentException if an argument's type is incompatible with the corresponding parameter type
   */
  public IASTType analyze(FunctionCallExpression expression, SemanticContext context) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    if (context == null) throw new NullSemanticArgumentException("context");
    expression.function().accept(visitor, context);
    Symbol symbol = context.symbol(expression.function());
    IASTType functionType = symbol.type();
    if (!(functionType instanceof FunctionType function)) throw new InvalidFunctionCallException(functionType);
    if (function.parameterTypes().size() != expression.arguments().size())
      throw new InvalidArgumentCountException(function.parameterTypes().size(), expression.arguments().size());
    for (int i = 0; i < expression.arguments().size(); i++) {
      IASTType argumentType = expression.arguments().get(i).accept(visitor, context).type();
      IASTType parameterType = function.parameterTypes().get(i);
      if (!context.checker().areCompatible(argumentType, parameterType))
        throw new IncompatibleArgumentException(i, parameterType, argumentType);
    }
    return function.returnType();
  }
}