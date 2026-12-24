package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.WhileStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.statement.NullStatementVisitorException;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.compiler.visitors.CompilerStatementVisitor;

/**
 * Compiles while loop statements into bytecode instructions,
 * managing condition evaluations, body executions, and loop control jump labels.
 */
public final class WhileStatementCompiler {

  /**
   * The statement visitor used to compile loop body statements.
   */
  private final CompilerStatementVisitor statementVisitor;

  /**
   * Creates a new while statement compiler with the specified statement visitor.
   *
   * @param statementVisitor the statement visitor used to compile loop body statements
   * @throws NullStatementVisitorException if {@code statementVisitor} is {@code null}
   */
  public WhileStatementCompiler(CompilerStatementVisitor statementVisitor) {
    if (statementVisitor == null) throw new NullStatementVisitorException();
    this.statementVisitor = statementVisitor;
  }

  /**
   * Compiles the specified while statement within the given function context.
   *
   * @param statement the while statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(WhileStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    Label conditionLabel = builder.createLabel();
    Label endLabel = builder.createLabel();
    builder.mark(conditionLabel);
    statement.condition().accept(dispatch.expressions(), context);
    builder.emit(ControlOpCode.JMP_IF_FALSE, endLabel);
    context.enterLoop(endLabel, conditionLabel);
    statement.body().accept(statementVisitor, context);
    context.exitLoop();
    builder.emit(ControlOpCode.JMP, conditionLabel);
    builder.mark(endLabel);
    return null;
  }
}