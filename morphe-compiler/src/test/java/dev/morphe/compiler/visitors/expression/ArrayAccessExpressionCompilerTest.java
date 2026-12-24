package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.ArrayAccessExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayAccessExpressionCompilerTest {

  private BytecodeBuilder builder;
  private CompilerFunctionContext functionContext;
  private ArrayAccessExpressionCompiler compiler;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    CompilerContext compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    functionContext = new CompilerFunctionContext(compilerContext, null);
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(compilerContext);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    CompilerExpressionVisitor expressionVisitor = astVisitor.expressionVisitor();
    compiler = new ArrayAccessExpressionCompiler(expressionVisitor);
  }

  @Test
  void shouldRejectNullExpressionVisitor() {
    assertThrows(NullExpressionVisitorException.class, () -> new ArrayAccessExpressionCompiler(null));
  }

  @Test
  void shouldCompileArrayAccessExpressionSuccessfully() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    LiteralExpression arrayExpr = new LiteralExpression(range, "arr");
    LiteralExpression indexExpr = new LiteralExpression(range, 0);
    ArrayAccessExpression expression = new ArrayAccessExpression(range, arrayExpr, indexExpr);
    compiler.compile(expression, functionContext);
    assertTrue(builder.instructionCount() > 0);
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