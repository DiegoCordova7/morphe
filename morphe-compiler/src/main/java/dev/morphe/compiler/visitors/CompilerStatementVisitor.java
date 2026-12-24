package dev.morphe.compiler.visitors;

import dev.morphe.ast.statement.*;
import dev.morphe.ast.visitor.IStatementVisitor;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.visitors.statement.*;

/**
 * Visits abstract syntax tree (AST) statement nodes and dispatches them
 * to their respective statement compilers during bytecode generation.
 */
public final class CompilerStatementVisitor implements IStatementVisitor<Void, CompilerFunctionContext> {

  /**
   * The compiler responsible for processing block statements.
   */
  private final BlockStatementCompiler blockStatement;

  /**
   * The compiler responsible for processing expression statements.
   */
  private final ExpressionStatementCompiler expressionStatement;

  /**
   * The compiler responsible for processing variable declaration statements.
   */
  private final VariableDeclarationStatementCompiler variableDeclarationStatement;

  /**
   * The compiler responsible for processing assignment statements.
   */
  private final AssignmentStatementCompiler assignmentStatement;

  /**
   * The compiler responsible for processing if conditional statements.
   */
  private final IfStatementCompiler ifStatement;

  /**
   * The compiler responsible for processing pattern match statements.
   */
  private final MatchStatementCompiler matchStatement;

  /**
   * The compiler responsible for processing while loop statements.
   */
  private final WhileStatementCompiler whileStatement;

  /**
   * The compiler responsible for processing do-while loop statements.
   */
  private final DoWhileStatementCompiler doWhileStatement;

  /**
   * The compiler responsible for processing for loop statements.
   */
  private final ForStatementCompiler forStatement;

  /**
   * The compiler responsible for processing break statements.
   */
  private final BreakStatementCompiler breakStatement;

  /**
   * The compiler responsible for processing continue statements.
   */
  private final ContinueStatementCompiler continueStatement;

  /**
   * The compiler responsible for processing return statements.
   */
  private final ReturnStatementCompiler returnStatement;

  /**
   * The compiler responsible for processing destructuring statements.
   */
  private final DestructuringStatementCompiler destructuringStatement;

  /**
   * Creates a new compiler statement visitor and initializes its underlying statement compilers.
   */
  public CompilerStatementVisitor() {
    this.blockStatement = new BlockStatementCompiler(this);
    this.expressionStatement = new ExpressionStatementCompiler();
    this.variableDeclarationStatement = new VariableDeclarationStatementCompiler();
    this.assignmentStatement = new AssignmentStatementCompiler();
    this.ifStatement = new IfStatementCompiler(this);
    this.matchStatement = new MatchStatementCompiler(this);
    this.whileStatement = new WhileStatementCompiler(this);
    this.doWhileStatement = new DoWhileStatementCompiler(this);
    this.forStatement = new ForStatementCompiler(this);
    this.breakStatement = new BreakStatementCompiler();
    this.continueStatement = new ContinueStatementCompiler();
    this.returnStatement = new ReturnStatementCompiler();
    this.destructuringStatement = new DestructuringStatementCompiler();
  }

  /**
   * Visits a block statement node.
   *
   * @param statement the block statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BlockStatement statement, CompilerFunctionContext context) {
    return blockStatement.compile(statement, context);
  }

  /**
   * Visits an expression statement node.
   *
   * @param statement the expression statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ExpressionStatement statement, CompilerFunctionContext context) {
    return expressionStatement.compile(statement, context);
  }

  /**
   * Visits a variable declaration statement node.
   *
   * @param statement the variable declaration statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariableDeclarationStatement statement, CompilerFunctionContext context) {
    return variableDeclarationStatement.compile(statement, context);
  }

  /**
   * Visits an assignment statement node.
   *
   * @param statement the assignment statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(AssignmentStatement statement, CompilerFunctionContext context) {
    return assignmentStatement.compile(statement, context);
  }

  /**
   * Visits an if conditional statement node.
   *
   * @param statement the if statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(IfStatement statement, CompilerFunctionContext context) {
    return ifStatement.compile(statement, context);
  }

  /**
   * Visits a pattern match statement node.
   *
   * @param statement the match statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(MatchStatement statement, CompilerFunctionContext context) {
    return matchStatement.compile(statement, context);
  }

  /**
   * Visits a while loop statement node.
   *
   * @param statement the while statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(WhileStatement statement, CompilerFunctionContext context) {
    return whileStatement.compile(statement, context);
  }

  /**
   * Visits a do-while loop statement node.
   *
   * @param statement the do-while statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DoWhileStatement statement, CompilerFunctionContext context) {
    return doWhileStatement.compile(statement, context);
  }

  /**
   * Visits a for loop statement node.
   *
   * @param statement the for statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ForStatement statement, CompilerFunctionContext context) {
    return forStatement.compile(statement, context);
  }

  /**
   * Visits a break statement node.
   *
   * @param statement the break statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BreakStatement statement, CompilerFunctionContext context) {
    return breakStatement.compile(context);
  }

  /**
   * Visits a continue statement node.
   *
   * @param statement the continue statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ContinueStatement statement, CompilerFunctionContext context) {
    return continueStatement.compile(context);
  }

  /**
   * Visits a return statement node.
   *
   * @param statement the return statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ReturnStatement statement, CompilerFunctionContext context) {
    return returnStatement.compile(statement, context);
  }

  /**
   * Visits a destructuring statement node.
   *
   * @param statement the destructuring statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DestructuringStatement statement, CompilerFunctionContext context) {
    return destructuringStatement.compile(statement, context);
  }
}