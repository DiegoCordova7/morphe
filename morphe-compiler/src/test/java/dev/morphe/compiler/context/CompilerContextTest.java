package dev.morphe.compiler.context;

import dev.morphe.ast.type.FunctionType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.compiler.exception.context.DuplicateFunctionException;
import dev.morphe.compiler.exception.context.FunctionNotFoundException;
import dev.morphe.compiler.exception.context.NullSymbolException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.compiler.visitors.*;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CompilerContextTest {

  private BytecodeBuilder builder;
  private SemanticContext semanticContext;
  private NativeInstructionResolver nativeInstructions;
  private CompilerContext context;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    semanticContext = new SemanticContext();
    nativeInstructions = new NativeInstructionResolver();
    context = new CompilerContext(builder, semanticContext, nativeInstructions);
  }

  @Test
  void shouldExposeComponentsThroughGetters() {
    assertEquals(builder, context.builder());
    assertEquals(semanticContext, context.semantic());
    assertEquals(nativeInstructions, context.nativeInstructions());
  }

  @Test
  void shouldSetAndGetDispatch() {
    assertNull(context.dispatch());
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(context);
    CompilerPatternVisitor pattern = new CompilerPatternVisitor(typeResolver);
    CompilerExpressionVisitor expression = new CompilerExpressionVisitor(typeResolver);
    CompilerStatementVisitor statement = new CompilerStatementVisitor();
    CompilerDispatch dispatch = new CompilerDispatch(expression, statement, pattern);
    context.dispatch(dispatch);
    assertEquals(dispatch, context.dispatch());
  }

  @Test
  void shouldRegisterAndRetrieveFunctionIndex() {
    Symbol symbol = new Symbol("foo", SymbolKind.FUNCTION, new FunctionType(List.of(), PrimitiveType.VOID), false);
    context.registerFunction(symbol, 42);
    assertEquals(42, context.functionIndex(symbol));
  }

  @Test
  void shouldRejectNullSymbolOnRegister() {
    assertThrows(NullSymbolException.class, () -> context.registerFunction(null, 1));
  }

  @Test
  void shouldRejectDuplicateFunctionRegistration() {
    Symbol symbol = new Symbol("foo", SymbolKind.FUNCTION, new FunctionType(List.of(), PrimitiveType.VOID), false);
    context.registerFunction(symbol, 1);
    assertThrows(DuplicateFunctionException.class, () -> context.registerFunction(symbol, 2));
  }

  @Test
  void shouldRejectNullSymbolOnFunctionIndexLookup() {
    assertThrows(NullSymbolException.class, () -> context.functionIndex(null));
  }

  @Test
  void shouldThrowWhenFunctionNotFound() {
    Symbol symbol = new Symbol("missing", SymbolKind.FUNCTION, new FunctionType(List.of(), PrimitiveType.VOID), false);
    assertThrows(FunctionNotFoundException.class, () -> context.functionIndex(symbol));
  }
}