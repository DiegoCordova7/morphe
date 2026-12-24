package dev.morphe.compiler.visitors.pattern;

import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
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

class DefaultPatternCompilerTest {

  private BytecodeBuilder builder;
  private DefaultPatternCompiler compiler;
  private Label matchedLabel;
  private Label failedLabel;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    CompilerContext compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    CompilerFunctionContext functionContext = new CompilerFunctionContext(compilerContext, null);
    matchedLabel = builder.createLabel();
    failedLabel = builder.createLabel();
    patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    compiler = new DefaultPatternCompiler();
  }

  @Test
  void shouldEmitJmpInstructionToMatchedLabel() {
    compiler.compile(patternContext);
    assertEquals(1, builder.instructionCount());
    assertEquals(ControlOpCode.JMP, builder.instructionAt(0).opcode());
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
  }
}