package dev.morphe.compiler.context;

import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.compiler.exception.context.DuplicateFunctionException;
import dev.morphe.compiler.exception.context.FunctionNotFoundException;
import dev.morphe.compiler.exception.context.NullSymbolException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.visitors.context.SemanticContext;

import java.util.HashMap;
import java.util.Map;

/**
 * Maintains the mutable state and context required during the compilation
 * of a Morphe program into bytecode.
 */
public final class CompilerContext {

  /**
   * The bytecode builder used to emit instructions.
   */
  private final BytecodeBuilder builder;

  /**
   * The semantic context providing type and scope information.
   */
  private final SemanticContext semantic;

  /**
   * The resolver for native runtime instructions.
   */
  private final NativeInstructionResolver nativeInstructions;

  /**
   * The compiler dispatch router for traversing AST nodes.
   */
  private CompilerDispatch dispatch;

  /**
   * The mapping of function symbols to their assigned bytecode function indices.
   */
  private final Map<Symbol, Integer> functions;

  /**
   * Creates a new compiler context with the specified builder, semantic context, and native instructions.
   *
   * @param builder the bytecode builder used to emit instructions
   * @param semantic the semantic context providing type and scope information
   * @param nativeInstructions the resolver for native runtime instructions
   */
  public CompilerContext(BytecodeBuilder builder, SemanticContext semantic, NativeInstructionResolver nativeInstructions) {
    this.builder = builder;
    this.semantic = semantic;
    this.nativeInstructions = nativeInstructions;
    this.dispatch = null;
    functions = new HashMap<>();
  }

  /**
   * Returns the bytecode builder associated with this context.
   *
   * @return the bytecode builder
   */
  public BytecodeBuilder builder() {
    return builder;
  }

  /**
   * Returns the semantic context associated with this compilation.
   *
   * @return the semantic context
   */
  public SemanticContext semantic() {
    return semantic;
  }

  /**
   * Sets the compiler dispatch router for traversing AST nodes.
   *
   * @param dispatch the compiler dispatch instance
   */
  public void dispatch(CompilerDispatch dispatch) {
    this.dispatch = dispatch;
  }

  /**
   * Returns the compiler dispatch router.
   *
   * @return the compiler dispatch instance
   */
  public CompilerDispatch dispatch() {
    return dispatch;
  }

  /**
   * Returns the native instruction resolver.
   *
   * @return the native instruction resolver
   */
  public NativeInstructionResolver nativeInstructions() {
    return nativeInstructions;
  }

  /**
   * Registers a function symbol with its corresponding bytecode function index.
   *
   * @param symbol the function symbol to register
   * @param functionIndex the assigned function index in the bytecode program
   * @throws NullSymbolException if {@code symbol} is {@code null}
   * @throws DuplicateFunctionException if {@code symbol} is already registered
   */
  public void registerFunction(Symbol symbol, int functionIndex) {
    if (symbol == null) throw new NullSymbolException("symbol");
    if (functions.containsKey(symbol)) throw new DuplicateFunctionException(symbol);
    functions.put(symbol, functionIndex);
  }

  /**
   * Retrieves the bytecode function index associated with the specified symbol.
   *
   * @param symbol the function symbol to look up
   * @return the assigned function index
   * @throws NullSymbolException if {@code symbol} is {@code null}
   * @throws FunctionNotFoundException if {@code symbol} is not registered
   */
  public int functionIndex(Symbol symbol) {
    if (symbol == null) throw new NullSymbolException("symbol");
    Integer index = functions.get(symbol);
    if (index == null) throw new FunctionNotFoundException(symbol);
    return index;
  }
}