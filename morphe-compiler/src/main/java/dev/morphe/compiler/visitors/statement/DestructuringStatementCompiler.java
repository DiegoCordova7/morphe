package dev.morphe.compiler.visitors.statement;

import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.instructions.opcodes.CompositeOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.visitors.CompilerDispatch;
import dev.morphe.semantic.symbol.Symbol;

import java.util.List;

/**
 * Compiles destructuring statements into bytecode instructions,
 * evaluating subject expressions, extracting fields from composite types,
 * and allocating and storing the bound variable slots.
 */
public final class DestructuringStatementCompiler {

  /**
   * Compiles the specified destructuring statement within the given function context.
   *
   * @param statement the destructuring statement to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(DestructuringStatement statement, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    CompilerDispatch dispatch = context.compiler().dispatch();
    int subjectSlot = context.allocateTemporarySlot();
    builder.emit(ScopeOpCode.DECLARE, subjectSlot);
    statement.expression().accept(dispatch.expressions(), context);
    builder.emit(ScopeOpCode.STORE, subjectSlot);
    List<Symbol> boundSymbols = context.compiler().semantic().destructuringSymbols(statement);
    int index = 0;
    for (DestructuringStatement.FieldBinding binding : statement.bindings()) {
      builder.emit(ScopeOpCode.LOAD, subjectSlot);
      int fieldNameConstant = builder.constant(new StringConstant(binding.fieldName()));
      builder.emit(CompositeOpCode.GET_FIELD, fieldNameConstant);
      Symbol varSymbol = boundSymbols.get(index++);
      int varSlot = context.allocateSlot(varSymbol);
      builder.emit(ScopeOpCode.DECLARE, varSlot);
      builder.emit(ScopeOpCode.STORE, varSlot);
    }
    return null;
  }
}