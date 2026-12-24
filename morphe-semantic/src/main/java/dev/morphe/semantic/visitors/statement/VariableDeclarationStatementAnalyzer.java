package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.statement.VariableDeclarationStatement;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.MissingInitializerException;
import dev.morphe.semantic.exception.type.IncompatibleTypesException;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.type.TypeResolver;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;

import static dev.morphe.semantic.visitors.validator.SemanticArgumentValidator.validateArguments;

/**
 * Performs semantic analysis of variable declaration statements in Morphe programs.
 *
 * <p>A variable declaration statement introduces a local variable or constant
 * into the current semantic scope. This analyzer resolves the declared type,
 * verifies constant initialization rules, defines the symbol in the symbol table,
 * and validates any provided initializer expression against the declared type.
 * </p>
 */
public final class VariableDeclarationStatementAnalyzer {

  /**
   * Analyzes and validates a variable declaration statement within the given semantic context.
   *
   * @param statement the variable declaration statement being analyzed
   * @param context the shared semantic analysis context
   * @param visitor the expression visitor used to analyze initializer expressions
   * @return the statement result indicating whether control flow unconditionally exits
   * @throws NullSemanticArgumentException if {@code statement}, {@code context}, or {@code visitor} is {@code null}
   * @throws MissingInitializerException if a constant declaration lacks an initializer expression
   * @throws IncompatibleTypesException if the initializer expression type is incompatible with the declared type
   */
  public StatementResult analyze(VariableDeclarationStatement statement, SemanticContext context,
                                 SemanticExpressionVisitor visitor) {
    validateArguments(statement, "statement", context);
    if (statement.isConstant() && statement.initializer() == null)
      throw new MissingInitializerException(statement.name());
    IASTType declaredType = new TypeResolver(context.symbols()).resolve(statement.type());
    SymbolKind kind = statement.isConstant() ? SymbolKind.CONSTANT : SymbolKind.VARIABLE;
    Symbol symbol = new Symbol(statement.name(), kind, declaredType, false);
    context.symbols().define(symbol);
    context.symbol(statement, symbol);
    if (statement.initializer() != null) {
      IASTType initializerType = statement.initializer().accept(visitor, context).type();
      if (!context.checker().areCompatible(initializerType, declaredType))
        throw new IncompatibleTypesException(declaredType, initializerType);
    }
    return new StatementResult(false);
  }
}