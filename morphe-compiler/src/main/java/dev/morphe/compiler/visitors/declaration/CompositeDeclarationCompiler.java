package dev.morphe.compiler.visitors.declaration;

import dev.morphe.ast.declaration.CompositeDeclaration;
import dev.morphe.ast.type.CompositeType;
import dev.morphe.ast.type.IASTType;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;

import java.util.ArrayList;
import java.util.List;

/**
 * Compiles composite type declarations into their corresponding bytecode type structures.
 */
public final class CompositeDeclarationCompiler {

  /**
   * The compiler type resolver used to resolve field types and trait references.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new composite declaration compiler with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used to resolve field and trait types
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompositeDeclarationCompiler(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified composite declaration and registers its type with the bytecode builder.
   *
   * @param declaration the composite declaration to compile
   * @param context the global compiler context
   * @return {@code null} upon successful compilation
   */
  public Void compile(CompositeDeclaration declaration, CompilerContext context) {
    List<IBytecodeType> compiledTraits = new ArrayList<>(declaration.traits().size());
    declaration.traits().forEach(trait -> compiledTraits.add(typeResolver.resolve(trait)));
    List<CompositeBytecodeType.CompositeBytecodeField> fields = new ArrayList<>(declaration.fields().size());
    for (CompositeType.CompositeField field : declaration.fields()) {
      IBytecodeType fieldType = typeResolver.resolve(field.type());
      fields.add(new CompositeBytecodeType.CompositeBytecodeField(field.name(), fieldType));
    }
    CompositeBytecodeType type = new CompositeBytecodeType(declaration.name(), compiledTraits, fields);
    context.builder().type(type);
    return null;
  }
}