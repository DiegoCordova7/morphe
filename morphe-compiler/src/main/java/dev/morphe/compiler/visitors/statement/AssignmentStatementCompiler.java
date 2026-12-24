package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.expression.ArrayAccessExpression;
import dev.morphe.ast.expression.FieldAccessExpression;
import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.operator.AssignmentOperator;
import dev.morphe.ast.statement.AssignmentStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.instructions.opcodes.*;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.operator.ArithmeticOpCodeResolver;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.exception.statement.InvalidAssignmentTargetException;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles assignment statements into bytecode instructions,
 * handling simple and compound assignments across variables, array elements, and composite fields.
 */
public final class AssignmentStatementCompiler {

  /**
   * Compiles the specified assignment statement within the given function context,
   * routing between simple and compound assignment compilation depending on the operator.
   *
   * @param statement the assignment statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   * @throws InvalidAssignmentTargetException if the assignment target expression is invalid
   */
  public Void compile(AssignmentStatement statement, CompilerFunctionContext context) {
    if (statement.operator() == AssignmentOperator.ASSIGN) compileSimple(statement, context);
    else compileCompound(statement, context);
    return null;
  }

  /**
   * Compiles simple assignment statements for variables, array accesses, and field accesses.
   *
   * @param statement the assignment statement to compile
   * @param context the function compilation context
   * @throws InvalidAssignmentTargetException if the assignment target expression is invalid
   */
  private void compileSimple(AssignmentStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    IExpression target = statement.target();
    BytecodeBuilder builder = context.compiler().builder();
    if (target instanceof VariableExpression) {
      Symbol symbol = context.compiler()
          .semantic()
          .symbol(statement);
      statement.value().accept(dispatch.expressions(), context);
      builder.emit(ScopeOpCode.STORE, context.slot(symbol));
      return;
    }

    if (target instanceof ArrayAccessExpression access) {
      access.array().accept(dispatch.expressions(), context);
      access.index().accept(dispatch.expressions(), context);
      statement.value().accept(dispatch.expressions(), context);
      builder.emit(ArrayOpCode.ARRAY_SET);
      return;
    }

    if (target instanceof FieldAccessExpression access) {
      access.target().accept(dispatch.expressions(), context);
      statement.value().accept(dispatch.expressions(), context);
      int fieldIndex = builder.constant(new StringConstant(access.field()));
      builder.emit(CompositeOpCode.SET_FIELD, fieldIndex);
      return;
    }
    throw new InvalidAssignmentTargetException(target.getClass().getSimpleName());
  }

  /**
   * Compiles compound assignment statements by delegating to target-specific compound compilation handlers.
   *
   * @param statement the compound assignment statement to compile
   * @param context the function compilation context
   * @throws InvalidAssignmentTargetException if the assignment target expression is invalid
   */
  private void compileCompound(AssignmentStatement statement, CompilerFunctionContext context) {
    IExpression target = statement.target();
    if (target instanceof VariableExpression) {
      compileVariableCompound(statement, context);
      return;
    }
    if (target instanceof ArrayAccessExpression access) {
      compileArrayCompound(access, statement, context);
      return;
    }
    if (target instanceof FieldAccessExpression access) {
      compileFieldCompound(access, statement, context);
      return;
    }
    throw new InvalidAssignmentTargetException(target.getClass().getSimpleName());
  }

  /**
   * Compiles compound assignments targeting local variables.
   *
   * @param statement the assignment statement
   * @param context the function compilation context
   */
  private void compileVariableCompound(AssignmentStatement statement,
                                       CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    Symbol symbol = context.compiler().semantic().symbol(statement);
    builder.emit(ScopeOpCode.LOAD, context.slot(symbol));
    statement.value().accept(dispatch.expressions(), context);
    builder.emit(ArithmeticOpCodeResolver.resolve(statement.operator()));
    builder.emit(ScopeOpCode.STORE, context.slot(symbol));
  }

  /**
   * Compiles compound assignments targeting array elements.
   *
   * @param access the array access expression target
   * @param statement the assignment statement
   * @param context the function compilation context
   */
  private void compileArrayCompound(ArrayAccessExpression access, AssignmentStatement statement, CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    access.array().accept(dispatch.expressions(), context);
    access.index().accept(dispatch.expressions(), context);
    builder.emit(StackOpCode.DUP2);
    builder.emit(ArrayOpCode.ARRAY_GET);
    statement.value().accept(dispatch.expressions(), context);
    builder.emit(ArithmeticOpCodeResolver.resolve(statement.operator()));
    builder.emit(ArrayOpCode.ARRAY_SET);
  }

  /**
   * Compiles compound assignments targeting composite fields.
   *
   * @param access the field access expression target
   * @param statement the assignment statement
   * @param context the function compilation context
   */
  private void compileFieldCompound(FieldAccessExpression access, AssignmentStatement statement,
                                    CompilerFunctionContext context) {
    CompilerDispatch dispatch = context.compiler().dispatch();
    BytecodeBuilder builder = context.compiler().builder();
    access.target().accept(dispatch.expressions(), context);
    builder.emit(StackOpCode.DUP);
    int fieldIndex = builder.constant(new StringConstant(access.field()));
    builder.emit(CompositeOpCode.GET_FIELD, fieldIndex);
    statement.value().accept(dispatch.expressions(), context);
    builder.emit(ArithmeticOpCodeResolver.resolve(statement.operator()));
    builder.emit(CompositeOpCode.SET_FIELD, fieldIndex);
  }
}