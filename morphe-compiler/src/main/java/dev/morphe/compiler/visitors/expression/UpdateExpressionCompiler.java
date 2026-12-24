package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.UpdateExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.IntegerConstant;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.bytecode.instructions.opcodes.StackOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.expression.InvalidUpdateTargetException;
import dev.morphe.compiler.operator.UpdateOpCodeResolver;
import dev.morphe.semantic.symbol.Symbol;

/**
 * Compiles update expressions (such as increment and decrement operations) into bytecode instructions,
 * loading variable slots, applying update opcodes, and storing updated values.
 */
public final class UpdateExpressionCompiler {

  /**
   * Compiles the specified update expression within the given function context.
   *
   * @param expression the update expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   * @throws InvalidUpdateTargetException if the update target is not a variable expression
   */
  public Void compile(UpdateExpression expression, CompilerFunctionContext context) {
    if (!(expression.operand() instanceof VariableExpression variable))
      throw new InvalidUpdateTargetException(expression.operand().getClass().getSimpleName());
    compileVariable(variable, expression, context);
    return null;
  }

  /**
   * Compiles the variable update operation by loading its slot, calculating the updated value,
   * and storing it back into the symbol slot.
   *
   * @param variable the target variable expression
   * @param expression the update expression containing the operator
   * @param context the function compilation context
   */
  private void compileVariable(VariableExpression variable, UpdateExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    Symbol symbol = context.compiler().semantic().symbol(variable);
    int slot = context.slot(symbol);
    builder.emit(ScopeOpCode.LOAD, slot);
    builder.emit(StackOpCode.DUP);
    int one = builder.constant(new IntegerConstant(1));
    builder.emit(StackOpCode.PUSH, one);
    builder.emit(UpdateOpCodeResolver.resolve(expression.operator()));
    builder.emit(ScopeOpCode.STORE, slot);
  }
}