package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.AttemptExpression;
import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.ast.statement.IStatement;
import dev.morphe.ast.type.ErrorKind;
import dev.morphe.ast.type.ErrorType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.type.FunctionBytecodeType;
import dev.morphe.bytecode.type.VoidBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.natives.NativeInstructionResolver;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerASTVisitor;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttemptExpressionCompilerTest {

  private BytecodeBuilder builder;
  private CompilerContext compilerContext;
  private CompilerFunctionContext functionContext;
  private AttemptExpressionCompiler compiler;

  @BeforeEach
  void setUp() {
    builder = new BytecodeBuilder();
    compilerContext = new CompilerContext(builder, new SemanticContext(), new NativeInstructionResolver());
    CompilerTypeResolver typeResolver = new CompilerTypeResolver(compilerContext);
    CompilerASTVisitor astVisitor = new CompilerASTVisitor(typeResolver);
    CompilerDispatch dispatch = new CompilerDispatch(
        astVisitor.expressionVisitor(), astVisitor.statementVisitor(), astVisitor.patternVisitor()
    );
    compilerContext.dispatch(dispatch);
    functionContext = new CompilerFunctionContext(compilerContext, null);
    compiler = new AttemptExpressionCompiler();
  }

  @Test
  void shouldCompileAttemptExpressionSuccessfully() {
    AttemptExpression attemptExpression = getAttemptExpression();
    SemanticContext semanticContext = compilerContext.semantic();
    ExpressionResult intResult = new ExpressionResult(PrimitiveType.INTEGER, false);
    IStatement bodyStmt = attemptExpression.body().statements().get(0);
    if (bodyStmt instanceof ExpressionStatement exprStmt) {
      semanticContext.expressionResult(exprStmt.expression(), intResult);
    }
    IStatement handlerAction = attemptExpression.handlers().get(0).action();
    if (handlerAction instanceof ExpressionStatement exprStmt) {
      semanticContext.expressionResult(exprStmt.expression(), intResult);
    } else if (handlerAction instanceof BlockStatement blockStmt && !blockStmt.statements().isEmpty()) {
      IStatement nestedStmt = blockStmt.statements().get(0);
      if (nestedStmt instanceof ExpressionStatement exprStmt) {
        semanticContext.expressionResult(exprStmt.expression(), intResult);
      }
    }
    semanticContext.expressionResult(attemptExpression.fallback(), intResult);
    compiler.compile(attemptExpression, functionContext);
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

  private AttemptExpression getAttemptExpression() {
    SourceRange range = new SourceRange(new SourcePosition(1, 1, 1), new SourcePosition(1, 1, 2));
    BlockStatement body = new BlockStatement(range, List.of(new ExpressionStatement(range, new LiteralExpression(range, 1))));
    ErrorType errorType = new ErrorType(ErrorKind.DIVISION_BY_ZERO);
    ExpressionStatement handlerAction = new ExpressionStatement(range, new LiteralExpression(range, 0));
    AttemptExpression.ErrorHandler handler = new AttemptExpression.ErrorHandler(errorType, handlerAction);
    LiteralExpression fallback = new LiteralExpression(range, -1);
    return new AttemptExpression(range, body, fallback, List.of(handler));
  }
}