package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.ast.type.AnonymousCompositeType;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.NamedType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.pattern.UnknownCompositeFieldException;
import dev.morphe.semantic.exception.symbol.DuplicateSymbolException;
import dev.morphe.semantic.exception.type.IncompatibleTypesException;
import dev.morphe.semantic.exception.type.InvalidTypeSymbolException;
import dev.morphe.semantic.exception.type.UnknownTypeException;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.result.StatementResult;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs semantic analysis of destructuring statements in Morphe programs.
 *
 * <p>A destructuring statement unpacks fields from a composite value into
 * newly declared local variables based on a specified composite type.
 * This analyzer resolves the declared type, validates that the source expression
 * type is compatible with the target structure, matches each field binding
 * against the composite definition, and defines the resulting variable symbols
 * in the current lexical scope.
 * </p>
 */
public final class DestructuringStatementAnalyzer {

  /**
   * Analyzes and validates a destructuring statement within the given semantic context.
   *
   * @param stmt the destructuring statement being analyzed
   * @param context the shared semantic analysis context
   * @return the statement result indicating whether control flow unconditionally exits
   * @throws NullSemanticArgumentException if {@code stmt} or {@code context} is {@code null}
   * @throws UnknownTypeException if the declared type name cannot be resolved
   * @throws InvalidTypeSymbolException if the resolved type is not a composite type
   * @throws IncompatibleTypesException if the source expression type is incompatible with the declared type
   * @throws UnknownCompositeFieldException if a bound field does not exist in the composite type
   * @throws DuplicateSymbolException if a bound variable name is already defined locally in the current scope
   */
  public StatementResult analyze(DestructuringStatement stmt, SemanticContext context) {
    if (stmt == null) throw new NullSemanticArgumentException("statement");
    if (context == null) throw new NullSemanticArgumentException("context");
    IASTType rawDeclaredType = new NamedType(stmt.typeName());
    IASTType declaredType = context.resolver().resolve(rawDeclaredType);
    if (declaredType == null) throw new UnknownTypeException(stmt.typeName());
    List<CompositeType.CompositeField> compositeFields;
    if (declaredType instanceof CompositeType comp) compositeFields = comp.fields();
    else if (declaredType instanceof AnonymousCompositeType anon) compositeFields = anon.fields();
    else throw new InvalidTypeSymbolException(stmt.typeName());
    stmt.expression().accept(context.expressionVisitor(), context);
    ExpressionResult exprResult = context.expressionResult(stmt.expression());
    IASTType exprType = exprResult.type();
    if (!context.checker().areCompatible(exprType, declaredType)) throw new IncompatibleTypesException(declaredType, exprType);
    List<Symbol> boundSymbols = new ArrayList<>();
    for (DestructuringStatement.FieldBinding binding : stmt.bindings()) {
      String fieldName = binding.fieldName();
      String varName = binding.variableName();
      CompositeType.CompositeField matchingField = compositeFields.stream()
          .filter(f -> f.name().equals(fieldName))
          .findFirst()
          .orElse(null);
      if (matchingField == null) throw new UnknownCompositeFieldException(stmt.typeName(), fieldName);
      if (context.scope().resolveLocal(varName) != null) throw new DuplicateSymbolException(varName);
      Symbol variableSymbol = new Symbol(varName, SymbolKind.VARIABLE, matchingField.type(), false);
      context.scope().define(variableSymbol);
      boundSymbols.add(variableSymbol);
    }
    context.destructuringSymbols(stmt, boundSymbols);
    return new StatementResult(false);
  }
}