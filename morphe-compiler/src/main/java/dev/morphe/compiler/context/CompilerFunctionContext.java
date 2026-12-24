package dev.morphe.compiler.context;

import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.CaptureDefinition;
import dev.morphe.bytecode.program.CaptureSourceKind;
import dev.morphe.compiler.exception.context.DuplicateSlotException;
import dev.morphe.compiler.exception.context.NotInLoopException;
import dev.morphe.compiler.exception.context.NullCompilerContextException;
import dev.morphe.compiler.exception.context.NullLabelException;
import dev.morphe.compiler.exception.context.NullSymbolException;
import dev.morphe.compiler.exception.context.SlotNotFoundException;
import dev.morphe.compiler.exception.context.SymbolNotAvailableException;
import dev.morphe.semantic.symbol.Symbol;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages lexical scope, local variable slots, variable captures in closures,
 * and loop control flow labels during function compilation.
 */
public final class CompilerFunctionContext {

  /**
   * The global compiler context.
   */
  private final CompilerContext compiler;

  /**
   * The enclosing parent function context, or {@code null} if top-level.
   */
  private final CompilerFunctionContext parent;

  /**
   * Mapping of local symbols to their assigned slot indices.
   */
  private final Map<Symbol, Integer> slots = new HashMap<>();

  /**
   * Mapping of captured symbols to their assigned capture definition index.
   */
  private final Map<Symbol, Integer> captures = new HashMap<>();

  /**
   * Ordered list of capture definitions for this function.
   */
  private final List<CaptureDefinition> captureDefinitions = new ArrayList<>();

  /**
   * Stack of break labels for nested loop control structures.
   */
  private final Deque<Label> breakLabels = new ArrayDeque<>();

  /**
   * Stack of continue labels for nested loop control structures.
   */
  private final Deque<Label> continueLabels = new ArrayDeque<>();

  /**
   * The next available local variable slot index.
   */
  private int nextSlot;

  /**
   * Creates a new function compilation context with the specified compiler context and optional parent function context.
   *
   * @param compiler the global compiler context
   * @param parent the enclosing parent function context, or {@code null} if top-level
   * @throws NullCompilerContextException if {@code compiler} is {@code null}
   */
  public CompilerFunctionContext(CompilerContext compiler, CompilerFunctionContext parent) {
    if (compiler == null) throw new NullCompilerContextException();
    this.compiler = compiler;
    this.parent = parent;
  }

  /**
   * Returns the global compiler context.
   *
   * @return the compiler context
   */
  public CompilerContext compiler() {
    return compiler;
  }

  /**
   * Returns the enclosing parent function context.
   *
   * @return the parent function context, or {@code null} if none
   */
  public CompilerFunctionContext parent() {
    return parent;
  }

  /**
   * Allocates a new local variable slot for the specified symbol.
   *
   * @param symbol the symbol to allocate a slot for
   * @return the assigned slot index
   * @throws NullSymbolException if {@code symbol} is {@code null}
   * @throws DuplicateSlotException if {@code symbol} already has an allocated slot
   */
  public int allocateSlot(Symbol symbol) {
    if (symbol == null) throw new NullSymbolException("symbol");
    if (slots.containsKey(symbol)) throw new DuplicateSlotException(symbol);
    int slot = nextSlot++;
    slots.put(symbol, slot);
    return slot;
  }

  /**
   * Retrieves the local slot index assigned to the specified symbol.
   *
   * @param symbol the symbol to look up
   * @return the assigned slot index
   * @throws NullSymbolException if {@code symbol} is {@code null}
   * @throws SlotNotFoundException if {@code symbol} has no assigned slot
   */
  public int slot(Symbol symbol) {
    if (symbol == null) throw new NullSymbolException("symbol");
    Integer slot = slots.get(symbol);
    if (slot == null) throw new SlotNotFoundException(symbol);
    return slot;
  }

  /**
   * Checks whether the specified symbol has an allocated local slot.
   *
   * @param symbol the symbol to check
   * @return {@code true} if a slot is allocated; {@code false} otherwise
   * @throws NullSymbolException if {@code symbol} is {@code null}
   */
  public boolean hasSlot(Symbol symbol) {
    if (symbol == null) throw new NullSymbolException("symbol");
    return slots.containsKey(symbol);
  }

  /**
   * Returns the total number of local slots allocated in this function.
   *
   * @return the total slot count
   */
  public int slotCount() {
    return nextSlot;
  }

  /**
   * Allocates a temporary slot for internal compiler expressions.
   *
   * @return the allocated temporary slot index
   */
  public int allocateTemporarySlot() {
    return nextSlot++;
  }

  /**
   * Captures an outer scope symbol for use inside a closure.
   *
   * @param symbol the symbol to capture
   * @return the capture definition index
   * @throws NullSymbolException if {@code symbol} is {@code null}
   * @throws SymbolNotAvailableException if {@code symbol} is not available in enclosing scopes
   */
  public int capture(Symbol symbol) {
    if (symbol == null) throw new NullSymbolException("symbol");
    Integer existing = captures.get(symbol);
    if (existing != null) return existing;
    CaptureDefinition definition = resolveCapture(symbol);
    int index = captureDefinitions.size();
    captureDefinitions.add(definition);
    captures.put(symbol, index);
    return index;
  }

  /**
   * Returns an immutable list of all captured definitions for this function.
   *
   * @return the list of capture definitions
   */
  public List<CaptureDefinition> captures() {
    return List.copyOf(captureDefinitions);
  }

  /**
   * Returns the total number of captured variables.
   *
   * @return the capture count
   */
  public int captureCount() {
    return captureDefinitions.size();
  }

  /**
   * Resolves a capture definition recursively from enclosing parent scopes.
   *
   * @param symbol the symbol to resolve
   * @return the resolved capture definition
   * @throws SymbolNotAvailableException if the symbol is not available from an enclosing function
   */
  private CaptureDefinition resolveCapture(Symbol symbol) {
    if (parent == null) throw new SymbolNotAvailableException(symbol);
    if (parent.hasSlot(symbol)) return new CaptureDefinition(CaptureSourceKind.LOCAL, parent.slot(symbol));
    int parentCapture = parent.capture(symbol);
    return new CaptureDefinition(CaptureSourceKind.CAPTURE, parentCapture);
  }

  /**
   * Pushes break and continue labels onto the loop control stack when entering a loop.
   *
   * @param breakLabel the label to jump to on loop break
   * @param continueLabel the label to jump to on loop continue
   * @throws NullLabelException if {@code breakLabel} or {@code continueLabel} is {@code null}
   */
  public void enterLoop(Label breakLabel, Label continueLabel) {
    if (breakLabel == null) throw new NullLabelException("breakLabel");
    if (continueLabel == null) throw new NullLabelException("continueLabel");
    breakLabels.push(breakLabel);
    continueLabels.push(continueLabel);
  }

  /**
   * Pops the current loop control labels from the stack upon exiting a loop.
   *
   * @throws NotInLoopException if not currently inside a loop
   */
  public void exitLoop() {
    if (breakLabels.isEmpty() || continueLabels.isEmpty()) throw new NotInLoopException();
    breakLabels.pop();
    continueLabels.pop();
  }

  /**
   * Returns the break label for the innermost enclosing loop.
   *
   * @return the break label
   * @throws NotInLoopException if not currently inside a loop
   */
  public Label breakLabel() {
    if (breakLabels.isEmpty()) throw new NotInLoopException();
    return breakLabels.peek();
  }

  /**
   * Returns the continue label for the innermost enclosing loop.
   *
   * @return the continue label
   * @throws NotInLoopException if not currently inside a loop
   */
  public Label continueLabel() {
    if (continueLabels.isEmpty()) throw new NotInLoopException();
    return continueLabels.peek();
  }
}