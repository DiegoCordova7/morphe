package dev.morphe.semantic.result;

import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.symbol.SymbolKind;

/**
 * Represents the semantic result of resolving a variable or symbol,
 * encapsulating its evaluated AST type and symbol classification kind.
 */
public final class VariableResult {

  /** The resolved AST type of the variable or symbol. */
  private final IASTType type;

  /** The symbol classification kind of the resolved entity. */
  private final SymbolKind kind;

  /**
   * Creates a new variable result with the specified type and symbol kind.
   *
   * @param type the resolved AST type of the variable
   * @param kind the symbol classification kind
   */
  public VariableResult(IASTType type, SymbolKind kind) {
    this.type = type;
    this.kind = kind;
  }

  /**
   * Returns the resolved AST type of the variable.
   *
   * @return the AST type
   */
  public IASTType type() {
    return type;
  }

  /**
   * Returns the symbol classification kind of the variable.
   *
   * @return the symbol kind
   */
  public SymbolKind kind() {
    return kind;
  }
}