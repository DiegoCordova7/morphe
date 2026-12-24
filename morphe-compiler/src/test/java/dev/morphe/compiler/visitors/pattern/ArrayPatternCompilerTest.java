package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.pattern.ArrayPattern;
import dev.morphe.ast.pattern.IPattern;
import dev.morphe.ast.pattern.LiteralPattern;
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
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayPatternCompilerTest {

  private BytecodeBuilder builder;
  private ArrayPatternCompiler compiler;
  private Label matchedLabel;
  private Label failedLabel;
  private CompilerPatternContext patternContext;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    CompilerContext compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(compilerContext);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    CompilerDispatch dispatch = new CompilerDispatch(
        astVisitor.expressionVisitor(), astVisitor.statementVisitor(), astVisitor.patternVisitor()
    );
    compilerContext.dispatch(dispatch);
    CompilerFunctionContext functionContext = new CompilerFunctionContext(compilerContext, null);
    matchedLabel = builder.createLabel();
    failedLabel = builder.createLabel();
    patternContext = new CompilerPatternContext(functionContext, 0, matchedLabel, failedLabel);
    compiler = new ArrayPatternCompiler();
  }

  @Test
  void shouldCompileArrayPatternSuccessfullyAndGenerateInstructions() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    IPattern elementPattern = new LiteralPattern(range, 100);
    ArrayPattern arrayPattern = new ArrayPattern(range, List.of(elementPattern), null);
    compiler.compile(arrayPattern, patternContext);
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
}