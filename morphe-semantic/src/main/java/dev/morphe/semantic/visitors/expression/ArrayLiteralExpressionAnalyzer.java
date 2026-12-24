package dev.morphe.semantic.visitors.expression;

import dev.morphe.ast.expression.ArrayLiteralExpression;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.type.ArrayType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.InvalidArrayElementTypeException;
import dev.morphe.semantic.type.TypeChecker;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

/**
 * Performs semantic analysis of array literal expressions.
 *
 * <p>An array literal expression evaluates a collection of element expressions
 * against an expected array type, ensuring that all elements conform to the
 * required array element type according to Morphe's type compatibility rules.
 * </p>
 */
public final class ArrayLiteralExpressionAnalyzer {

  /** The expression visitor used to analyze individual array element expressions. */
  private final SemanticExpressionVisitor visitor;

  /**
   * Creates a new array literal expression analyzer using the specified expression visitor.
   *
   * @param visitor the visitor used to analyze individual array element expressions
   * @throws NullSemanticArgumentException if {@code visitor} is {@code null}
   */
  public ArrayLiteralExpressionAnalyzer(SemanticExpressionVisitor visitor) {
    if (visitor == null) throw new NullSemanticArgumentException("visitor");
    this.visitor = visitor;
  }

  /**
   * Analyzes an array literal expression within the given semantic context.
   *
   * @param expression the array literal expression being analyzed
   * @param context the shared semantic analysis context
   * @return the resolved array type of the expression
   * @throws NullSemanticArgumentException if {@code expression} or {@code context} is {@code null}
   * @throws InvalidArrayElementTypeException if the expected type is not an array or if an element's type is incompatible
   */
  public IASTType analyze(ArrayLiteralExpression expression, SemanticContext context) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    if (context == null) throw new NullSemanticArgumentException("context");
    IASTType expectedType = context.expectedType();
    if (!(expectedType instanceof ArrayType arrayType)) throw new InvalidArrayElementTypeException(null, expectedType);
    IASTType elementType = arrayType.elementType();
    for (IExpression element : expression.elements()) {
      IASTType actualType = element.accept(visitor, context).type();
      if (!isCompatible(actualType, elementType, context.checker()))
        throw new InvalidArrayElementTypeException(elementType, actualType);
    }
    return expectedType;
  }

  /**
   * Determines whether an actual element type is compatible with the expected element type
   * by checking compatibility in both directions.
   *
   * @param actualType the actual evaluated type of the element
   * @param expectedType the expected element type
   * @param checker the type compatibility checker
   * @return {@code true} if the types are compatible; {@code false} otherwise
   */
  private boolean isCompatible(IASTType actualType, IASTType expectedType, TypeChecker checker) {
    return checker.areCompatible(actualType, expectedType) || checker.areCompatible(expectedType, actualType);
  }
}