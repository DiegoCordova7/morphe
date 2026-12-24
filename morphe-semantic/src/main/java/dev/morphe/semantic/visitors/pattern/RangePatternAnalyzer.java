package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.IPattern;
import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.pattern.RangePattern;
import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.InvalidRangeException;
import dev.morphe.semantic.exception.pattern.UnsupportedRangeTypeException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

import static dev.morphe.semantic.visitors.validator.SemanticArgumentValidator.validateArguments;

/**
 * Performs semantic analysis of range patterns in Morphe programs.
 *
 * <p>A range pattern specifies a start and end boundary value used in pattern
 * matching. This analyzer validates that the expected type supports ranges
 * (integers or doubles), ensures both boundaries match the expected type via
 * literal inspection or symbol resolution, and validates that the start boundary
 * does not exceed the end boundary.</p>
 */
public final class RangePatternAnalyzer {

  /**
   * Analyzes a range pattern within the given semantic context.
   *
   * @param pattern the range pattern being analyzed
   * @param context the shared semantic analysis context
   * @param visitor the pattern visitor used for recursive pattern checks
   * @return always {@code null}
   * @throws NullSemanticArgumentException if {@code pattern}, {@code context}, or {@code visitor} is {@code null}
   * @throws UnsupportedRangeTypeException if the expected type or a boundary type is not a valid numeric range type
   * @throws InvalidRangeException if the start boundary value exceeds the end boundary value
   */
  public Void analyze(RangePattern pattern, SemanticContext context, SemanticPatternVisitor visitor) {
    validateArguments(pattern, "pattern", context);
    if (visitor == null) throw new NullSemanticArgumentException("visitor");
    IASTType expectedType = context.expectedType();
    if (!isRangeType(expectedType)) throw new UnsupportedRangeTypeException(expectedType);
    validateBoundary(pattern.start(), expectedType, context);
    validateBoundary(pattern.end(), expectedType, context);
    validateBounds(pattern.start(), pattern.end());
    return null;
  }

  /**
   * Determines whether an AST type is a valid numeric type for ranges.
   *
   * @param type the AST type to evaluate
   * @return {@code true} if the type is integer or double; {@code false} otherwise
   */
  private boolean isRangeType(IASTType type) {
    return type == PrimitiveType.INTEGER || type == PrimitiveType.DOUBLE;
  }

  /**
   * Validates a range pattern boundary (start or end) against the expected type.
   *
   * @param boundary the boundary pattern node
   * @param expectedType the expected numeric range type
   * @param context the shared semantic analysis context
   * @throws UnsupportedRangeTypeException if the boundary pattern kind or type is invalid
   */
  private void validateBoundary(IPattern boundary, IASTType expectedType, SemanticContext context) {
    if (boundary instanceof LiteralPattern literal) {
      validateLiteralBoundary(literal, expectedType);
      return;
    }
    if (boundary instanceof VariablePattern variable) {
      validateVariableBoundary(variable, expectedType, context);
      return;
    }
    throw new UnsupportedRangeTypeException(expectedType);
  }

  /**
   * Validates that a literal boundary matches the expected numeric range type.
   *
   * @param literal the literal pattern boundary
   * @param expectedType the expected numeric range type
   * @throws UnsupportedRangeTypeException if the literal value is not a supported number or has a mismatched type
   */
  private void validateLiteralBoundary(LiteralPattern literal, IASTType expectedType) {
    Object value = literal.value();
    if (!(value instanceof Number)) throw new UnsupportedRangeTypeException(expectedType);
    IASTType actualType = resolveNumericType(value, expectedType);
    if (actualType != expectedType) throw new UnsupportedRangeTypeException(expectedType);
  }

  /**
   * Validates that a variable pattern boundary resolves to a symbol matching the expected range type.
   *
   * @param variable the variable pattern boundary
   * @param expectedType the expected numeric range type
   * @param context the shared semantic analysis context
   * @throws UnsupportedRangeTypeException if the variable symbol type does not match the expected type
   */
  private void validateVariableBoundary(VariablePattern variable, IASTType expectedType, SemanticContext context) {
    Symbol symbol = context.symbols().resolve(variable.name());
    if (symbol == null || symbol.type() != expectedType) {
      throw new UnsupportedRangeTypeException(expectedType);
    }
  }

  /**
   * Resolves the corresponding primitive AST type for a numeric literal object value.
   *
   * @param value the numeric object value
   * @param expectedType the expected range type used for exception reporting
   * @return {@link PrimitiveType#INTEGER} or {@link PrimitiveType#DOUBLE}
   * @throws UnsupportedRangeTypeException if the numeric type is not supported
   */
  private IASTType resolveNumericType(Object value, IASTType expectedType) {
    if (value instanceof Integer || value instanceof Long) return PrimitiveType.INTEGER;
    if (value instanceof Double || value instanceof Float) return PrimitiveType.DOUBLE;
    throw new UnsupportedRangeTypeException(expectedType);
  }

  /**
   * Validates that the start boundary value does not exceed the end boundary value in literal ranges.
   *
   * @param start the start boundary pattern
   * @param end the end boundary pattern
   * @throws InvalidRangeException if the start value is greater than the end value
   */
  private void validateBounds(IPattern start, IPattern end) {
    if (!(start instanceof LiteralPattern left)) return;
    if (!(end instanceof LiteralPattern right)) return;
    if (!(left.value() instanceof Number leftValue)) return;
    if (!(right.value() instanceof Number rightValue)) return;
    if (leftValue.doubleValue() > rightValue.doubleValue()) throw new InvalidRangeException(leftValue, rightValue);
  }
}