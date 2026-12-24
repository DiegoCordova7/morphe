package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.ForStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.statement.NullStatementVisitorException;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.compiler.visitors.CompilerStatementVisitor;

/**
 * Compiles for loop statements into bytecode instructions,
 * handling initializations, loop condition checks, body iterations, and updates.
 */
public final class ForStatementCompiler {

  /**
   * The statement visitor used to compile initialization, body, and update statements.
   */
  private final CompilerStatementVisitor statementVisitor;

  /**
   * Creates a new for statement compiler with the specified statement visitor.
   *
   * @param statementVisitor the statement visitor used to compile initialization, body, and update statements
   * @throws NullStatementVisitorException if {@code statementVisitor} is {@code null}
   */
  public ForStatementCompiler(CompilerStatementVisitor statementVisitor) {
    if (statementVisitor == null) throw new NullStatementVisitorException();
    this.statementVisitor = statementVisitor;
  }

  /**
   * Compiles the specified for statement within the given function context.
   *
   * @param statement the for statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(ForStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    if (statement.initialization() != null) statement.initialization().accept(statementVisitor, context);
    Label condition = builder.createLabel();
    Label update = builder.createLabel();
    Label end = builder.createLabel();
    builder.mark(condition);
    statement.condition().accept(dispatch.expressions(), context);
    builder.emit(ControlOpCode.JMP_IF_FALSE, end);
    context.enterLoop(end, update);
    statement.body().accept(statementVisitor, context);
    builder.mark(update);
    if (statement.update() != null) statement.update().accept(statementVisitor, context);
    builder.emit(ControlOpCode.JMP, condition);
    context.exitLoop();
    builder.mark(end);
    return null;
  }
}