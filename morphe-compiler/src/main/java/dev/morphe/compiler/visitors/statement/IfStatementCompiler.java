package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.IfStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.statement.NullStatementVisitorException;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.compiler.visitors.CompilerStatementVisitor;

/**
 * Compiles conditional if statements into bytecode instructions,
 * managing conditional branching between then and else branches.
 */
public final class IfStatementCompiler {

  /**
   * The statement visitor used to compile branch statements.
   */
  private final CompilerStatementVisitor statementVisitor;

  /**
   * Creates a new if statement compiler with the specified statement visitor.
   *
   * @param statementVisitor the statement visitor used to compile branch statements
   * @throws NullStatementVisitorException if {@code statementVisitor} is {@code null}
   */
  public IfStatementCompiler(CompilerStatementVisitor statementVisitor) {
    if (statementVisitor == null) throw new NullStatementVisitorException();
    this.statementVisitor = statementVisitor;
  }

  /**
   * Compiles the specified if statement within the given function context.
   *
   * @param statement the if statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(IfStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    Label elseLabel = builder.createLabel();
    Label endLabel = builder.createLabel();
    statement.condition().accept(dispatch.expressions(), context);
    builder.emit(ControlOpCode.JMP_IF_FALSE, elseLabel);
    statement.thenBranch().accept(statementVisitor, context);
    if (statement.elseBranch() == null) {
      builder.mark(elseLabel);
      return null;
    }
    builder.emit(ControlOpCode.JMP, endLabel);
    builder.mark(elseLabel);
    statement.elseBranch().accept(statementVisitor, context);
    builder.mark(endLabel);
    return null;
  }
}