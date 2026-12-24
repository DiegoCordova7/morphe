package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.ArrayCreationExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayCreationExpressionCompilerTest {

  private BytecodeBuilder builder;
  private CompilerFunctionContext functionContext;
  private SemanticContext semanticContext;
  private CompilerExpressionVisitor expressionVisitor;
  private CompilerTypeResolver typeResolver;
  private ArrayCreationExpressionCompiler compiler;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    semanticContext = new SemanticContext();
    CompilerContext compilerContext = new CompilerContext(builder, semanticContext, new NativeInstructionResolver());
    functionContext = new CompilerFunctionContext(compilerContext, null);
    typeResolver = new CompilerTypeResolver(compilerContext);
    expressionVisitor = new CompilerASTVisitor(typeResolver).expressionVisitor();
    compiler = new ArrayCreationExpressionCompiler(expressionVisitor, typeResolver);
  }

  @Test
  void shouldRejectNullExpressionVisitor() {
    assertThrows(NullExpressionVisitorException.class, () -> new ArrayCreationExpressionCompiler(null, typeResolver));
  }

  @Test
  void shouldRejectNullTypeResolver() {
    assertThrows(NullTypeResolverException.class, () -> new ArrayCreationExpressionCompiler(expressionVisitor, null));
  }

  @Test
  void shouldCompileArrayCreationExpressionSuccessfully() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    LiteralExpression dimensionExpr = new LiteralExpression(range, 10);
    ArrayCreationExpression expression = new ArrayCreationExpression(range, PrimitiveType.INTEGER, List.of(dimensionExpr));
    ExpressionResult result = new ExpressionResult(PrimitiveType.INTEGER, false);
    semanticContext.expressionResult(expression, result);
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