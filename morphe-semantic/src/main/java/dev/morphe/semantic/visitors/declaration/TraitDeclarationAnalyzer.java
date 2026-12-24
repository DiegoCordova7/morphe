package dev.morphe.semantic.visitors.declaration;

import dev.morphe.ast.declaration.TraitDeclaration;
import dev.morphe.ast.type.TraitType;
import dev.morphe.semantic.visitors.context.SemanticContext;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;

import java.util.List;

import static dev.morphe.semantic.visitors.validator.SemanticArgumentValidator.validateArguments;

/**
 * Performs semantic analysis of trait declarations.
 *
 * <p>A trait declaration introduces a named trait type contract into the
 * semantic environment. This analyzer constructs the corresponding
 * {@link TraitType} from the declaration and registers it in the
 * current semantic scope as a {@link SymbolKind#TYPE} symbol.</p>
 *
 * <p>This analyzer is responsible only for the declaration-level operation
 * of constructing and registering the trait type. Validation of nested
 * or declaration-specific semantic rules is performed by the appropriate
 * semantic analysis components.
 * </p>
 */
public final class TraitDeclarationAnalyzer {

  /**
   * Analyzes and registers a trait type declaration.
   *
   * <p>The declaration's name and fields are used to construct a
   * {@link TraitType}. The resulting type is then associated with a
   * {@link Symbol} and defined in the current semantic scope.</p>
   *
   * @param declaration the trait declaration being analyzed
   * @param context the shared semantic analysis context
   * @return always {@code null}
   * @throws NullSemanticArgumentException if {@code declaration} or {@code context} is {@code null}
   */
  public Void analyze(TraitDeclaration declaration, SemanticContext context) {
    validateArguments(declaration, "declaration", context);
    List<TraitType.TraitField> fields = declaration.fields().stream()
        .map(field -> new TraitType.TraitField(
            field.name(),
            context.resolver().resolve(field.type())
        ))
        .toList();
    TraitType type = new TraitType(declaration.name(), fields);
    Symbol symbol = new Symbol(declaration.name(), SymbolKind.TRAIT, type, false);
    context.symbols().define(symbol);
    return null;
  }
}