package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.ast.statement.IStatement;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.statement.NullStatementVisitorException;
import dev.morphe.compiler.visitors.CompilerStatementVisitor;

import java.util.List;

/**
 * Compiles block statements into bytecode instructions,
 * visiting and compiling each sequential statement contained within the block.
 */
public final class BlockStatementCompiler {

  /**
   * The statement visitor used to compile inner block statements.
   */
  private final CompilerStatementVisitor statementVisitor;

  /**
   * Creates a new block statement compiler with the specified statement visitor.
   *
   * @param statementVisitor the statement visitor used to compile inner block statements
   * @throws NullStatementVisitorException if {@code statementVisitor} is {@code null}
   */
  public BlockStatementCompiler(CompilerStatementVisitor statementVisitor) {
    if (statementVisitor == null) throw new NullStatementVisitorException();
    this.statementVisitor = statementVisitor;
  }

  /**
   * Compiles the specified block statement within the given function context.
   *
   * @param statement the block statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(BlockStatement statement, CompilerFunctionContext context) {
    statement.statements().forEach(stmt -> stmt.accept(statementVisitor, context));
    return null;
  }
}