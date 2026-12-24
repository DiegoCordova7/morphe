package dev.morphe.compiler.visitors;

import dev.morphe.ast.declaration.*;
import dev.morphe.ast.expression.*;
import dev.morphe.ast.pattern.*;
import dev.morphe.ast.statement.*;
import dev.morphe.ast.visitor.IASTVisitor;
import dev.morphe.compiler.context.*;
import dev.morphe.compiler.type.CompilerTypeResolver;

/**
 * Acts as the central top-level abstract syntax tree (AST) visitor, coordinating
 * declaration, expression, statement, and pattern visiting during compilation.
 */
public final class CompilerASTVisitor implements IASTVisitor<Void, Void, CompilerContext,
    CompilerFunctionContext, CompilerPatternContext> {

  /**
   * The visitor responsible for processing pattern matching nodes.
   */
  private final CompilerPatternVisitor patterns;

  /**
   * The visitor responsible for processing expression nodes.
   */
  private final CompilerExpressionVisitor expressions;

  /**
   * The visitor responsible for processing statement nodes.
   */
  private final CompilerStatementVisitor statements;

  /**
   * The visitor responsible for processing declaration nodes.
   */
  private final CompilerDeclarationVisitor declarations;

  /**
   * Creates a new compiler AST visitor with the specified type resolver,
   * initializing all specialized component visitors.
   *
   * @param typeResolver the compiler type resolver used across visitors
   */
  public CompilerASTVisitor(CompilerTypeResolver typeResolver) {
    this.patterns = new CompilerPatternVisitor(typeResolver);
    this.expressions = new CompilerExpressionVisitor(typeResolver);
    this.statements = new CompilerStatementVisitor();
    this.declarations = new CompilerDeclarationVisitor(typeResolver);
  }

  /**
   * Returns the pattern visitor.
   *
   * @return the compiler pattern visitor
   */
  public CompilerPatternVisitor patternVisitor() {
    return patterns;
  }

  /**
   * Returns the expression visitor.
   *
   * @return the compiler expression visitor
   */
  public CompilerExpressionVisitor expressionVisitor() {
    return expressions;
  }

  /**
   * Returns the statement visitor.
   *
   * @return the compiler statement visitor
   */
  public CompilerStatementVisitor statementVisitor() {
    return statements;
  }

  /**
   * Visits a function declaration node.
   *
   * @param functionDeclaration the function declaration to visit
   * @param context the global compiler context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FunctionDeclaration functionDeclaration, CompilerContext context) {
    return declarations.visit(functionDeclaration, context);
  }

  /**
   * Visits a composite declaration node.
   *
   * @param compositeDeclaration the composite declaration to visit
   * @param context the global compiler context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositeDeclaration compositeDeclaration, CompilerContext context) {
    return declarations.visit(compositeDeclaration, context);
  }

  /**
   * Visits a trait declaration node.
   *
   * @param declaration the trait declaration being visited
   * @param context the global compiler context
   * @return always {@code null}
   */
  @Override
  public Void visit(TraitDeclaration declaration, CompilerContext context) {
    return declarations.visit(declaration, context);
  }

  /**
   * Visits a literal expression node.
   *
   * @param literalExpression the literal expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LiteralExpression literalExpression, CompilerFunctionContext context) {
    return expressions.visit(literalExpression, context);
  }

  /**
   * Visits a variable expression node.
   *
   * @param variableExpression the variable expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariableExpression variableExpression, CompilerFunctionContext context) {
    return expressions.visit(variableExpression, context);
  }

  /**
   * Visits a binary expression node.
   *
   * @param binaryExpression the binary expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BinaryExpression binaryExpression, CompilerFunctionContext context) {
    return expressions.visit(binaryExpression, context);
  }

  /**
   * Visits a unary expression node.
   *
   * @param unaryExpression the unary expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(UnaryExpression unaryExpression, CompilerFunctionContext context) {
    return expressions.visit(unaryExpression, context);
  }

  /**
   * Visits an update expression node.
   *
   * @param updateExpression the update expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(UpdateExpression updateExpression, CompilerFunctionContext context) {
    return expressions.visit(updateExpression, context);
  }

  /**
   * Visits an array literal expression node.
   *
   * @param arrayLiteralExpression the array literal expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayLiteralExpression arrayLiteralExpression, CompilerFunctionContext context) {
    return expressions.visit(arrayLiteralExpression, context);
  }

  /**
   * Visits an array access expression node.
   *
   * @param arrayAccessExpression the array access expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayAccessExpression arrayAccessExpression, CompilerFunctionContext context) {
    return expressions.visit(arrayAccessExpression, context);
  }

  /**
   * Visits an array creation expression node.
   *
   * @param arrayCreationExpression the array creation expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayCreationExpression arrayCreationExpression, CompilerFunctionContext context) {
    return expressions.visit(arrayCreationExpression, context);
  }

  /**
   * Visits an if conditional expression node.
   *
   * @param ifExpression the if expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(IfExpression ifExpression, CompilerFunctionContext context) {
    return expressions.visit(ifExpression, context);
  }

  /**
   * Visits a pattern match expression node.
   *
   * @param matchExpression the match expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(MatchExpression matchExpression, CompilerFunctionContext context) {
    return expressions.visit(matchExpression, context);
  }

  /**
   * Visits an attempt (error handling) expression node.
   *
   * @param attemptExpression the attempt expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(AttemptExpression attemptExpression, CompilerFunctionContext context) {
    return expressions.visit(attemptExpression, context);
  }

  /**
   * Visits a function call expression node.
   *
   * @param functionCallExpression the function call expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FunctionCallExpression functionCallExpression, CompilerFunctionContext context) {
    return expressions.visit(functionCallExpression, context);
  }

  /**
   * Visits a lambda expression node.
   *
   * @param lambdaExpression the lambda expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LambdaExpression lambdaExpression, CompilerFunctionContext context) {
    return expressions.visit(lambdaExpression, context);
  }

  /**
   * Visits a composite instance creation expression node.
   *
   * @param compositeInstanceExpression the composite instance expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositeInstanceExpression compositeInstanceExpression, CompilerFunctionContext context) {
    return expressions.visit(compositeInstanceExpression, context);
  }

  /**
   * Visits a field access expression node.
   *
   * @param fieldAccessExpression the field access expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FieldAccessExpression fieldAccessExpression, CompilerFunctionContext context) {
    return expressions.visit(fieldAccessExpression, context);
  }

  /**
   * Visits a default (wildcard) pattern node.
   *
   * @param defaultPattern the default pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DefaultPattern defaultPattern, CompilerPatternContext context) {
    return patterns.visit(defaultPattern, context);
  }

  /**
   * Visits a literal pattern node.
   *
   * @param literalPattern the literal pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LiteralPattern literalPattern, CompilerPatternContext context) {
    return patterns.visit(literalPattern, context);
  }

  /**
   * Visits a logical OR pattern node.
   *
   * @param orPattern the OR pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(OrPattern orPattern, CompilerPatternContext context) {
    return patterns.visit(orPattern, context);
  }

  /**
   * Visits a range pattern node.
   *
   * @param rangePattern the range pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(RangePattern rangePattern, CompilerPatternContext context) {
    return patterns.visit(rangePattern, context);
  }

  /**
   * Visits a variable binding pattern node.
   *
   * @param variablePattern the variable pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariablePattern variablePattern, CompilerPatternContext context) {
    return patterns.visit(variablePattern, context);
  }

  /**
   * Visits an array pattern node.
   *
   * @param arrayPattern the array pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayPattern arrayPattern, CompilerPatternContext context) {
    return patterns.visit(arrayPattern, context);
  }

  /**
   * Visits a composite structure pattern node.
   *
   * @param compositePattern the composite pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositePattern compositePattern, CompilerPatternContext context) {
    return patterns.visit(compositePattern, context);
  }

  /**
   * Visits a block statement node.
   *
   * @param blockStatement the block statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BlockStatement blockStatement, CompilerFunctionContext context) {
    return statements.visit(blockStatement, context);
  }

  /**
   * Visits an expression statement node.
   *
   * @param expressionStatement the expression statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ExpressionStatement expressionStatement, CompilerFunctionContext context) {
    return statements.visit(expressionStatement, context);
  }

  /**
   * Visits a variable declaration statement node.
   *
   * @param variableDeclarationStatement the variable declaration statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariableDeclarationStatement variableDeclarationStatement, CompilerFunctionContext context) {
    return statements.visit(variableDeclarationStatement, context);
  }

  /**
   * Visits an assignment statement node.
   *
   * @param assignmentStatement the assignment statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(AssignmentStatement assignmentStatement, CompilerFunctionContext context) {
    return statements.visit(assignmentStatement, context);
  }

  /**
   * Visits an if conditional statement node.
   *
   * @param ifStatement the if statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(IfStatement ifStatement, CompilerFunctionContext context) {
    return statements.visit(ifStatement, context);
  }

  /**
   * Visits a pattern match statement node.
   *
   * @param matchStatement the match statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(MatchStatement matchStatement, CompilerFunctionContext context) {
    return statements.visit(matchStatement, context);
  }

  /**
   * Visits a while loop statement node.
   *
   * @param whileStatement the while statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(WhileStatement whileStatement, CompilerFunctionContext context) {
    return statements.visit(whileStatement, context);
  }

  /**
   * Visits a do-while loop statement node.
   *
   * @param doWhileStatement the do-while statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DoWhileStatement doWhileStatement, CompilerFunctionContext context) {
    return statements.visit(doWhileStatement, context);
  }

  /**
   * Visits a for loop statement node.
   *
   * @param forStatement the for statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ForStatement forStatement, CompilerFunctionContext context) {
    return statements.visit(forStatement, context);
  }

  /**
   * Visits a break statement node.
   *
   * @param breakStatement the break statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BreakStatement breakStatement, CompilerFunctionContext context) {
    return statements.visit(breakStatement, context);
  }

  /**
   * Visits a continue statement node.
   *
   * @param continueStatement the continue statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ContinueStatement continueStatement, CompilerFunctionContext context) {
    return statements.visit(continueStatement, context);
  }

  /**
   * Visits a return statement node.
   *
   * @param returnStatement the return statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ReturnStatement returnStatement, CompilerFunctionContext context) {
    return statements.visit(returnStatement, context);
  }

  /**
   * Visits a destructuring statement node.
   *
   * @param destructuringStatement the destructuring statement to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DestructuringStatement destructuringStatement, CompilerFunctionContext context) {
    return statements.visit(destructuringStatement, context);
  }
}