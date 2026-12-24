package dev.morphe.compiler.visitors.pattern;

import dev.morphe.ast.pattern.CompositePattern;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.NamedType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.builder.Label;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.instructions.opcodes.CompositeOpCode;
import dev.morphe.bytecode.instructions.opcodes.ControlOpCode;
import dev.morphe.bytecode.instructions.opcodes.ScopeOpCode;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.pattern.CompositeFieldNotFoundException;
import dev.morphe.compiler.exception.pattern.NonCompositePatternTypeException;
import dev.morphe.compiler.exception.pattern.NullPatternContextException;
import dev.morphe.compiler.exception.pattern.NullPatternException;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;

/**
 * Compiles composite structure pattern matching constructs into bytecode instructions,
 * verifying type structures and matching individual fields recursively.
 */
public final class CompositePatternCompiler {

  /**
   * The compiler type resolver used to resolve composite types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new composite pattern compiler with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used to resolve composite types
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompositePatternCompiler(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified composite pattern against the subject within the given pattern context.
   *
   * @param pattern the composite pattern to compile
   * @param context the compiler pattern context managing control flow and slots
   * @return {@code null} upon successful compilation
   * @throws NullPatternException if {@code pattern} is {@code null}
   * @throws NullPatternContextException if {@code context} is {@code null}
   * @throws CompositeFieldNotFoundException if a field is not found in the composite type
   */
  public Void compile(CompositePattern pattern, CompilerPatternContext context) {
    if (pattern == null) throw new NullPatternException();
    if (context == null) throw new NullPatternContextException();
    BytecodeBuilder builder = context.function().compiler().builder();
    CompilerFunctionContext function = context.function();
    CompositeBytecodeType type = resolveCompositeType(pattern, context);
    for (CompositePattern.FieldPattern field : pattern.fields()) {
      int fieldIndex = type.fieldIndex(field.name());
      if (fieldIndex < 0) throw new CompositeFieldNotFoundException(field.name());
      int fieldConstant = builder.constant(new StringConstant(field.name()));
      int fieldSlot = function.allocateTemporarySlot();
      builder.emit(ScopeOpCode.DECLARE, fieldSlot);
      Label matched = builder.createLabel();
      builder.emit(ScopeOpCode.LOAD, context.subjectSlot());
      builder.emit(CompositeOpCode.GET_FIELD, fieldConstant);
      builder.emit(ScopeOpCode.STORE, fieldSlot);
      CompilerPatternContext fieldContext = new CompilerPatternContext(function, fieldSlot, matched, context.failed());
      field.pattern().accept(function.compiler().dispatch().patterns(), fieldContext);
      builder.mark(matched);
    }
    builder.emit(ControlOpCode.JMP, context.matched());
    return null;
  }

  /**
   * Resolves the composite bytecode type corresponding to the given composite pattern.
   *
   * @param pattern the composite pattern containing the type name
   * @param context the compiler pattern context providing semantic access
   * @return the resolved composite bytecode type
   * @throws NonCompositePatternTypeException if the resolved type is not a composite type
   */
  private CompositeBytecodeType resolveCompositeType(CompositePattern pattern, CompilerPatternContext context) {
    NamedType namedType = new NamedType(pattern.typeName());
    IASTType astType = context
        .function()
        .compiler()
        .semantic()
        .resolver()
        .resolve(namedType);
    IBytecodeType bytecodeType = typeResolver.resolve(astType);
    if (!(bytecodeType instanceof CompositeBytecodeType composite))
      throw new NonCompositePatternTypeException(pattern.typeName());
    return composite;
  }
}