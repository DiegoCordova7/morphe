package dev.morphe.semantic.visitors.context;

import dev.morphe.ast.IASTNode;
import dev.morphe.ast.declaration.FunctionDeclaration;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.ast.type.IASTType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.context.DestructuringSymbolsNotFoundException;
import dev.morphe.semantic.exception.context.ExpressionResultNotFoundException;
import dev.morphe.semantic.exception.context.SymbolNotFoundException;
import dev.morphe.semantic.exception.context.VisitorNotInitializedException;
import dev.morphe.semantic.natives.INativeFunction;
import dev.morphe.semantic.natives.NativeFunctionRegistry;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.scope.Scope;
import dev.morphe.semantic.scope.ScopeKind;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.symbol.SymbolTable;
import dev.morphe.semantic.type.*;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticPatternVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides the shared state and semantic analysis services used during
 * semantic analysis of a Morphe compilation unit.
 *
 * <p>The context owns the {@link SymbolTable} used to track declarations,
 * scopes, and symbol resolution. Type-related analysis is performed through
 * the {@link TypeResolver} and {@link TypeChecker} associated with the same
 * symbol table.
 * </p>
 *
 * <p>All type analysis services exposed by this context operate on the same
 * symbol table, ensuring that named type resolution and type compatibility
 * checks observe the same semantic scope.
 * </p>
 *
 * <p>The context also provides operations for entering and leaving lexical
 * scopes while preserving the shared semantic state.
 * </p>
 */
public final class SemanticContext {

  /** Registry containing all built-in native functions available in the semantic environment. */
  private final NativeFunctionRegistry natives;

  /** Mapping of AST nodes to their corresponding resolved symbols. */
  private final Map<IASTNode, Symbol> symbolsByNode = new HashMap<>();

  /** Mapping of function declarations to their resolved parameter symbols. */
  private final Map<FunctionDeclaration, List<Symbol>> functionParameters = new HashMap<>();

  /** Mapping of lambda expressions to their resolved parameter symbols. */
  private final Map<LambdaExpression, List<Symbol>> lambdaParameters = new HashMap<>();

  /** Mapping of destructuring statements to their introduced symbol bindings. */
  private final Map<DestructuringStatement, List<Symbol>> destructuringSymbols = new HashMap<>();

  /** The hierarchical symbol table managing variable, type, and function scopes. */
  private final SymbolTable symbols;

  /** The type resolver responsible for mapping AST types to semantic types. */
  private final TypeResolver resolver;

  /** The type checker used to validate type compatibility and subtype relationships. */
  private final TypeChecker checker;

  /** Mapping of expression nodes to their evaluated semantic analysis results. */
  private final Map<IExpression, ExpressionResult> expressionResults = new HashMap<>();

  /** The expected AST type for the current semantic analysis context. */
  private IASTType expectedType;

  /** The shared pattern visitor used for recursive pattern analysis. */
  private SemanticPatternVisitor patternVisitor;

  /** The shared expression visitor used for recursive expression analysis. */
  private SemanticExpressionVisitor expressionVisitor;

  /** The shared statement visitor used for recursive statement analysis. */
  private SemanticStatementVisitor statementVisitor;

  /**
   * Creates a semantic context with a new symbol table and the type analysis
   * services associated with it.
   *
   * <p>The created {@link TypeResolver} and {@link TypeChecker} share the
   * symbol table owned by this context.
   * </p>
   */
  public SemanticContext() {
    this.symbols = new SymbolTable();
    this.resolver = new TypeResolver(symbols);
    this.checker = new TypeChecker(symbols);
    this.natives = NativeFunctionRegistry.defaults();
    registerNativeSymbols();
  }

  /**
   * Returns the symbol table associated with this semantic context.
   *
   * @return the semantic symbol table
   */
  public SymbolTable symbols() {
    return symbols;
  }

  /**
   * Returns the type resolver associated with this semantic context.
   *
   * @return the type resolver
   */
  public TypeResolver resolver() {
    return resolver;
  }

  /**
   * Returns the type checker associated with this semantic context.
   *
   * @return the type checker
   */
  public TypeChecker checker() {
    return checker;
  }

  /**
   * Returns the currently active lexical scope.
   *
   * @return the current scope
   */
  public Scope scope() {
    return symbols.currentScope();
  }

  /**
   * Enters a new lexical scope of the specified kind.
   *
   * @param kind the kind of scope to enter
   */
  public void enterScope(ScopeKind kind) {
    symbols.enterScope(kind);
  }

  /**
   * Leaves the current lexical scope.
   *
   * <p>The global scope cannot be exited.</p>
   */
  public void exitScope() {
    symbols.exitScope();
  }

  /**
   * Returns the expected type currently supplied by the surrounding
   * semantic context.
   *
   * @return the expected type, or {@code null} if none is defined
   */
  public IASTType expectedType() {
    return expectedType;
  }

  /**
   * Sets the expected type supplied by the surrounding semantic context.
   *
   * @param expectedType the expected type
   */
  public void expectedType(IASTType expectedType) {
    this.expectedType = expectedType;
  }

  /**
   * Associates an expression result with the specified expression node.
   *
   * @param expression the expression node
   * @param result the semantic expression result
   * @throws NullSemanticArgumentException if {@code expression} or {@code result} is {@code null}
   */
  public void expressionResult(IExpression expression, ExpressionResult result) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    if (result == null) throw new NullSemanticArgumentException("result");
    expressionResults.put(expression, result);
  }

  /**
   * Returns the semantic expression result associated with the specified expression node.
   *
   * @param expression the expression node
   * @return the semantic expression result
   * @throws NullSemanticArgumentException if {@code expression} is {@code null}
   * @throws ExpressionResultNotFoundException if no semantic result is found for the expression
   */
  public ExpressionResult expressionResult(IExpression expression) {
    if (expression == null) throw new NullSemanticArgumentException("expression");
    ExpressionResult result = expressionResults.get(expression);
    if (result == null) throw new ExpressionResultNotFoundException();
    return result;
  }

  /**
   * Sets the expression visitor used in this semantic context.
   *
   * @param expressionVisitor the expression visitor
   * @throws NullSemanticArgumentException if {@code expressionVisitor} is {@code null}
   */
  public void expressionVisitor(SemanticExpressionVisitor expressionVisitor) {
    if (expressionVisitor == null) throw new NullSemanticArgumentException("expressionVisitor");
    this.expressionVisitor = expressionVisitor;
  }

  /**
   * Returns the expression visitor associated with this semantic context.
   *
   * @return the expression visitor
   * @throws VisitorNotInitializedException if the expression visitor has not been initialized
   */
  public SemanticExpressionVisitor expressionVisitor() {
    if (expressionVisitor == null) throw new VisitorNotInitializedException();
    return expressionVisitor;
  }

  /**
   * Sets the statement visitor used in this semantic context.
   *
   * @param statementVisitor the statement visitor
   * @throws NullSemanticArgumentException if {@code statementVisitor} is {@code null}
   */
  public void statementVisitor(SemanticStatementVisitor statementVisitor) {
    if (statementVisitor == null) throw new NullSemanticArgumentException("statementVisitor");
    this.statementVisitor = statementVisitor;
  }

  /**
   * Returns the statement visitor associated with this semantic context.
   *
   * @return the statement visitor
   * @throws VisitorNotInitializedException if the statement visitor has not been initialized
   */
  public SemanticStatementVisitor statementVisitor() {
    if (statementVisitor == null) throw new VisitorNotInitializedException();
    return statementVisitor;
  }

  /**
   * Sets the pattern visitor used in this semantic context.
   *
   * @param patternVisitor the pattern visitor
   * @throws NullSemanticArgumentException if {@code patternVisitor} is {@code null}
   */
  public void patternVisitor(SemanticPatternVisitor patternVisitor) {
    if (patternVisitor == null) throw new NullSemanticArgumentException("patternVisitor");
    this.patternVisitor = patternVisitor;
  }

  /**
   * Returns the pattern visitor associated with this semantic context.
   *
   * @return the pattern visitor
   * @throws VisitorNotInitializedException if the pattern visitor has not been initialized
   */
  public SemanticPatternVisitor patternVisitor() {
    if (patternVisitor == null) throw new VisitorNotInitializedException();
    return patternVisitor;
  }

  /**
   * Associates a semantic symbol with the specified AST node.
   *
   * @param node the AST node
   * @param symbol the semantic symbol
   * @throws NullSemanticArgumentException if {@code node} or {@code symbol} is {@code null}
   */
  public void symbol(IASTNode node, Symbol symbol) {
    if (node == null) throw new NullSemanticArgumentException("node");
    if (symbol == null) throw new NullSemanticArgumentException("symbol");
    symbolsByNode.put(node, symbol);
  }

  /**
   * Returns the semantic symbol associated with the specified AST node.
   *
   * @param node the AST node
   * @return the semantic symbol
   * @throws NullSemanticArgumentException if {@code node} is {@code null}
   * @throws SymbolNotFoundException if no semantic symbol is found for the node
   */
  public Symbol symbol(IASTNode node) {
    if (node == null) throw new NullSemanticArgumentException("node");
    Symbol symbol = symbolsByNode.get(node);
    if (symbol == null) throw new SymbolNotFoundException();
    return symbol;
  }

  /**
   * Registers the parameter symbols for a function declaration.
   *
   * @param declaration the function declaration
   * @param symbols the list of parameter symbols
   */
  public void parameterSymbols(FunctionDeclaration declaration, List<Symbol> symbols) {
    functionParameters.put(declaration, symbols);
  }

  /**
   * Returns the parameter symbols associated with a function declaration.
   *
   * @param declaration the function declaration
   * @return the list of parameter symbols, or {@code null} if none are registered
   */
  public List<Symbol> parameterSymbols(FunctionDeclaration declaration) {
    return functionParameters.get(declaration);
  }

  /**
   * Registers the parameter symbols for a lambda expression.
   *
   * @param expression the lambda expression
   * @param symbols the list of parameter symbols
   */
  public void parameterSymbols(LambdaExpression expression, List<Symbol> symbols) {
    lambdaParameters.put(expression, symbols);
  }

  /**
   * Returns the parameter symbols associated with a lambda expression.
   *
   * @param expression the lambda expression
   * @return the list of parameter symbols, or {@code null} if none are registered
   */
  public List<Symbol> parameterSymbols(LambdaExpression expression) {
    return lambdaParameters.get(expression);
  }

  /**
   * Registers the symbols declared by a destructuring statement.
   *
   * @param statement the destructuring statement
   * @param symbols the list of declared symbols
   * @throws NullSemanticArgumentException if {@code statement} or {@code symbols} is {@code null}
   */
  public void destructuringSymbols(DestructuringStatement statement, List<Symbol> symbols) {
    if (statement == null) throw new NullSemanticArgumentException("statement");
    if (symbols == null) throw new NullSemanticArgumentException("symbols");
    destructuringSymbols.put(statement, symbols);
  }

  /**
   * Returns the symbols associated with a destructuring statement.
   *
   * @param statement the destructuring statement
   * @return the list of declared symbols
   * @throws NullSemanticArgumentException if {@code statement} is {@code null}
   * @throws DestructuringSymbolsNotFoundException if no semantic symbols are found for the statement
   */
  public List<Symbol> destructuringSymbols(DestructuringStatement statement) {
    if (statement == null) throw new NullSemanticArgumentException("statement");
    List<Symbol> symbols = destructuringSymbols.get(statement);
    if (symbols == null) throw new DestructuringSymbolsNotFoundException();
    return symbols;
  }

  /**
   * Returns the native function registry available to this context.
   *
   * @return the native function registry
   */
  public NativeFunctionRegistry natives() {
    return natives;
  }

  /**
   * Defines symbols for all default native functions in the global symbol table.
   */
  private void registerNativeSymbols() {
    natives.functions().forEach(
        _native -> symbols.define(new Symbol(_native.name(), SymbolKind.FUNCTION, _native.type(), true))
    );
  }
}