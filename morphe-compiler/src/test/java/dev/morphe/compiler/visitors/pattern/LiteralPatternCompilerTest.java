package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.*;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LiteralPatternCompilerTest {

  private BytecodeBuilder builder;
  private CompilerContext compilerContext;
  private CompilerFunctionContext functionContext;
  private LiteralPatternCompiler compiler;
  private Label matchedLabel;
  private Label failedLabel;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    functionContext = new CompilerFunctionContext(compilerContext, null);
    matchedLabel = builder.createLabel();
    failedLabel = builder.createLabel();
    patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    compiler = new LiteralPatternCompiler();
  }

  @Test
  void shouldEmitLiteralMatchingInstructionsAndBuildSuccessfully() {
    LiteralPattern pattern = new LiteralPattern(
        new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2)), 42
    );
    compiler.compile(pattern, patternContext);
    assertEquals(5, builder.instructionCount());
    assertEquals(ScopeOpCode.LOAD, builder.instructionAt(0).opcode());
    assertEquals(StackOpCode.PUSH, builder.instructionAt(1).opcode());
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