package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.Instruction;
import dev.morphe.bytecode.instructions.opcodes.*;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.PrimitiveBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.symbol.Symbol;
import dev.morphe.semantic.symbol.SymbolKind;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VariablePatternCompilerTest {

  private BytecodeBuilder builder;
  private CompilerFunctionContext functionContext;
  private VariablePatternCompiler compiler;
  private Label matchedLabel;
  private Label failedLabel;
  private SemanticContext semanticContext;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    semanticContext = new SemanticContext();
    functionContext = new CompilerFunctionContext(
        new CompilerContext(builder, semanticContext, new NativeInstructionResolver()), null
    );
    matchedLabel = builder.createLabel();
    failedLabel = builder.createLabel();
    patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    compiler = new VariablePatternCompiler();
  }

  @Test
  void shouldCompileVariablePatternAndEmitCorrectInstructions() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    VariablePattern pattern = new VariablePattern(range, "x");
    Symbol symbol = new Symbol("x", SymbolKind.VARIABLE, PrimitiveType.INTEGER, false);
    semanticContext.symbol(pattern, symbol);
    functionContext.allocateSlot(symbol);
    compiler.compile(pattern, patternContext);
    assertEquals(5, builder.instructionCount());
    assertEquals(ScopeOpCode.LOAD, builder.instructionAt(0).opcode());
    assertEquals(ScopeOpCode.LOAD, builder.instructionAt(1).opcode());
    assertEquals(ComparisonOpCode.EQ, builder.instructionAt(2).opcode());
    assertEquals(ControlOpCode.JMP_IF_TRUE, builder.instructionAt(3).opcode());
    assertEquals(ControlOpCode.JMP, builder.instructionAt(4).opcode());
    builder.mark(matchedLabel);
    builder.mark(failedLabel);
    FunctionBytecodeType fnType = new FunctionBytecodeType(List.of(), VoidBytecodeType.INSTANCE);
    Label entryLabel = builder.createLabel();
    builder.mark(entryLabel);
    int fnIndex = builder.function("main", fnType, entryLabel);
    builder.completeFunction(fnIndex, List.of());
    builder.entryFunction(fnIndex);
    BytecodeProgram program = builder.build();
    assertNotNull(program);
    assertEquals(5, program.instructionCount());
  }
}