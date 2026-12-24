package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.*;
import dev.morphe.bytecode.instructions.opcodes.StackOpCode;
import dev.morphe.compiler.constant.CompilerConstantResolver;
import dev.morphe.compiler.context.CompilerFunctionContext;

/**
 * Compiles literal expressions into bytecode instructions,
 * resolving constant values and emitting push instructions.
 */
public final class LiteralExpressionCompiler {

  /**
   * Compiles the specified literal expression within the given function context.
   *
   * @param expression the literal expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(LiteralExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    IConstant constant = CompilerConstantResolver.resolve(expression.value());
    int index = builder.constant(constant);
    builder.emit(StackOpCode.PUSH, index);
    return null;
  }
}