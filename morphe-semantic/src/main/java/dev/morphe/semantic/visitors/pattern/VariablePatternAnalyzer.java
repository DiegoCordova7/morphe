package dev.morphe.semantic.visitors.pattern;

import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.IncompatiblePatternVariableTypeException;
import dev.morphe.semantic.exception.pattern.InvalidPatternVariableException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;

import static dev.morphe.semantic.visitors.validator.SemanticArgumentValidator.validateArguments;

/**
 * Performs semantic analysis of variable reference patterns in the Morphe AST.
 *
 * <p>A variable pattern refers to an existing variable in the current semantic
 * scope. The value of that variable is used as the pattern value.</p>
 *
 * <p>For example, when matching an {@code Integer} value against the pattern
 * {@code x}, the analyzer resolves {@code x} and verifies that its type is
 * compatible with the type expected by the enclosing match.</p>
 */
public final class VariablePatternAnalyzer {

  /**
   * Analyzes a variable pattern within the given semantic context.
   *
   * @param pattern the variable pattern being analyzed
   * @param context the shared semantic analysis context
   * @return always {@code null}
   * @throws NullSemanticArgumentException if {@code pattern} or {@code context} is {@code null}
   * @throws InvalidPatternVariableException if the resolved symbol does not represent a variable
   * @throws IncompatiblePatternVariableTypeException if the variable type does not match the expected pattern type
   */
  public Void analyze(VariablePattern pattern, SemanticContext context) {
    validateArguments(pattern, "pattern", context);
    IASTType expectedType = context.expectedType();
    if (context.symbols() == null) throw new InvalidPatternVariableException(pattern);
    Symbol symbol = context.symbols().resolve(pattern.name());
    if (symbol == null || symbol.kind() != SymbolKind.VARIABLE) throw new InvalidPatternVariableException(pattern);
    if (symbol.type() != expectedType) throw new IncompatiblePatternVariableTypeException(pattern);
    context.symbol(pattern, symbol);
    return null;
  }
}