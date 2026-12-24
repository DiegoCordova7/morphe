package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.pattern.ArrayPattern;
import dev.morphe.ast.pattern.LiteralPattern;
import dev.morphe.ast.pattern.RangePattern;
import dev.morphe.ast.pattern.VariablePattern;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.PrimitiveBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.pattern.UnsupportedRangeBoundaryException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RangePatternCompilerTest {

  private BytecodeBuilder builder;
  private CompilerContext compilerContext;
  private CompilerFunctionContext functionContext;
  private RangePatternCompiler compiler;
  private Label matchedLabel;
  private Label failedLabel;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    SemanticContext semanticContext = new SemanticContext();
    NativeInstructionResolver nativeInstructions = new NativeInstructionResolver();
    compilerContext = new CompilerContext(builder, semanticContext, nativeInstructions);
    functionContext = new CompilerFunctionContext(compilerContext, null);

    matchedLabel = builder.createLabel();
    failedLabel = builder.createLabel();

    patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    compiler = new RangePatternCompiler();
  }

  @Test
  void shouldCompileLiteralRangePatternSuccessfully() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    LiteralPattern startPattern = new LiteralPattern(range, 1);
    LiteralPattern endPattern = new LiteralPattern(range, 10);
    RangePattern rangePattern = new RangePattern(range, startPattern, endPattern);
    compiler.compile(rangePattern, patternContext);
    assertTrue(builder.instructionCount() > 0);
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
    assertFalse(program.isEmpty());
  }

  @Test
  void shouldRejectUnsupportedRangeBoundary() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    ArrayPattern invalidBoundary = new ArrayPattern(range, List.of(), null);
    LiteralPattern validBoundary = new LiteralPattern(range, 5);
    RangePattern rangePattern = new RangePattern(range, invalidBoundary, validBoundary);
    assertThrows(UnsupportedRangeBoundaryException.class, () -> compiler.compile(rangePattern, patternContext));
  }
}