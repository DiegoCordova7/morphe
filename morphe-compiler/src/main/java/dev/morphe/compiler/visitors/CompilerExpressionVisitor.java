package dev.morphe.compiler.visitors;

import dev.morphe.ast.expression.*;
import dev.morphe.ast.visitor.IExpressionVisitor;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.expression.*;

/**
 * Visits abstract syntax tree (AST) expression nodes and dispatches them
 * to their respective expression compilers during bytecode generation.
 */
public final class CompilerExpressionVisitor implements IExpressionVisitor<Void, CompilerFunctionContext> {

  /**
   * The compiler responsible for processing literal expressions.
   */
  private final LiteralExpressionCompiler literalExpression;

  /**
   * The compiler responsible for processing variable expressions.
   */
  private final VariableExpressionCompiler variableExpression;

  /**
   * The compiler responsible for processing binary expressions.
   */
  private final BinaryExpressionCompiler binaryExpression;

  /**
   * The compiler responsible for processing unary expressions.
   */
  private final UnaryExpressionCompiler unaryExpression;

  /**
   * The compiler responsible for processing update expressions.
   */
  private final UpdateExpressionCompiler updateExpression;

  /**
   * The compiler responsible for processing array literal expressions.
   */
  private final ArrayLiteralExpressionCompiler arrayLiteralExpression;

  /**
   * The compiler responsible for processing array creation expressions.
   */
  private final ArrayCreationExpressionCompiler arrayCreationExpression;

  /**
   * The compiler responsible for processing array access expressions.
   */
  private final ArrayAccessExpressionCompiler arrayAccessExpression;

  /**
   * The compiler responsible for processing composite instance creation expressions.
   */
  private final CompositeInstanceExpressionCompiler compositeInstanceExpression;

  /**
   * The compiler responsible for processing field access expressions.
   */
  private final FieldAccessExpressionCompiler fieldAccessExpression;

  /**
   * The compiler responsible for processing function call expressions.
   */
  private final FunctionCallExpressionCompiler functionCallExpression;

  /**
   * The compiler responsible for processing lambda expressions.
   */
  private final LambdaExpressionCompiler lambdaExpression;

  /**
   * The compiler responsible for processing if conditional expressions.
   */
  private final IfExpressionCompiler ifExpression;

  /**
   * The compiler responsible for processing pattern match expressions.
   */
  private final MatchExpressionCompiler matchExpression;

  /**
   * The compiler responsible for processing attempt (error handling) expressions.
   */
  private final AttemptExpressionCompiler attemptExpression;

  /**
   * Creates a new compiler expression visitor with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used by expression compilers
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompilerExpressionVisitor(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.literalExpression = new LiteralExpressionCompiler();
    this.variableExpression = new VariableExpressionCompiler();
    this.binaryExpression = new BinaryExpressionCompiler(this, typeResolver);
    this.unaryExpression = new UnaryExpressionCompiler(this);
    this.updateExpression = new UpdateExpressionCompiler();
    this.arrayLiteralExpression = new ArrayLiteralExpressionCompiler(this, typeResolver);
    this.arrayCreationExpression = new ArrayCreationExpressionCompiler(this, typeResolver);
    this.arrayAccessExpression = new ArrayAccessExpressionCompiler(this);
    this.compositeInstanceExpression = new CompositeInstanceExpressionCompiler(this, typeResolver);
    this.fieldAccessExpression = new FieldAccessExpressionCompiler(this);
    this.functionCallExpression = new FunctionCallExpressionCompiler(this);
    this.lambdaExpression = new LambdaExpressionCompiler(typeResolver, this);
    this.ifExpression = new IfExpressionCompiler(this);
    this.matchExpression = new MatchExpressionCompiler(this);
    this.attemptExpression = new AttemptExpressionCompiler();
  }

  /**
   * Visits a literal expression node.
   *
   * @param expression the literal expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LiteralExpression expression, CompilerFunctionContext context) {
    return literalExpression.compile(expression, context);
  }

  /**
   * Visits a variable expression node.
   *
   * @param expression the variable expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariableExpression expression, CompilerFunctionContext context) {
    return variableExpression.compile(expression, context);
  }

  /**
   * Visits a binary expression node.
   *
   * @param expression the binary expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(BinaryExpression expression, CompilerFunctionContext context) {
    return binaryExpression.compile(expression, context);
  }

  /**
   * Visits a unary expression node.
   *
   * @param expression the unary expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(UnaryExpression expression, CompilerFunctionContext context) {
    return unaryExpression.compile(expression, context);
  }

  /**
   * Visits an update expression node.
   *
   * @param expression the update expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(UpdateExpression expression, CompilerFunctionContext context) {
    return updateExpression.compile(expression, context);
  }

  /**
   * Visits an array literal expression node.
   *
   * @param expression the array literal expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayLiteralExpression expression, CompilerFunctionContext context) {
    return arrayLiteralExpression.compile(expression, context);
  }

  /**
   * Visits an array access expression node.
   *
   * @param expression the array access expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayAccessExpression expression, CompilerFunctionContext context) {
    return arrayAccessExpression.compile(expression, context);
  }

  /**
   * Visits an array creation expression node.
   *
   * @param expression the array creation expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayCreationExpression expression, CompilerFunctionContext context) {
    return arrayCreationExpression.compile(expression, context);
  }

  /**
   * Visits an if conditional expression node.
   *
   * @param expression the if expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(IfExpression expression, CompilerFunctionContext context) {
    return ifExpression.compile(expression, context);
  }

  /**
   * Visits a pattern match expression node.
   *
   * @param expression the match expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(MatchExpression expression, CompilerFunctionContext context) {
    return matchExpression.compile(expression, context);
  }

  /**
   * Visits an attempt (error handling) expression node.
   *
   * @param expression the attempt expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(AttemptExpression expression, CompilerFunctionContext context) {
    return attemptExpression.compile(expression, context);
  }

  /**
   * Visits a function call expression node.
   *
   * @param expression the function call expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FunctionCallExpression expression, CompilerFunctionContext context) {
    return functionCallExpression.compile(expression, context);
  }

  /**
   * Visits a lambda expression node.
   *
   * @param expression the lambda expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LambdaExpression expression, CompilerFunctionContext context) {
    return lambdaExpression.compile(expression, context);
  }

  /**
   * Visits a composite instance creation expression node.
   *
   * @param expression the composite instance expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositeInstanceExpression expression, CompilerFunctionContext context) {
    return compositeInstanceExpression.compile(expression, context);
  }

  /**
   * Visits a field access expression node.
   *
   * @param expression the field access expression to visit
   * @param context the function compilation context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(FieldAccessExpression expression, CompilerFunctionContext context) {
    return fieldAccessExpression.compile(expression, context);
  }
}