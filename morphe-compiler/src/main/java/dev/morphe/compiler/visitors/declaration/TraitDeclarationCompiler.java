package dev.morphe.compiler.visitors.declaration;

import dev.morphe.ast.declaration.TraitDeclaration;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.bytecode.type.TraitBytecodeType;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;

import java.util.ArrayList;
import java.util.List;

/**
 * Compiles trait type declarations into their corresponding bytecode type structures.
 */
public final class TraitDeclarationCompiler {

  /**
   * The compiler type resolver used to resolve field types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new trait declaration compiler with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used to resolve field types
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public TraitDeclarationCompiler(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified trait declaration and registers its type with the bytecode builder.
   *
   * @param declaration the trait declaration to compile
   * @param context the global compiler context
   * @return {@code null} upon successful compilation
   */
  public Void compile(TraitDeclaration declaration, CompilerContext context) {
    List<TraitBytecodeType.TraitBytecodeField> fields = new ArrayList<>(declaration.fields().size());
    declaration.fields().forEach(field -> fields.add(
        new TraitBytecodeType.TraitBytecodeField(field.name(), typeResolver.resolve(field.type())))
    );
    TraitBytecodeType type = new TraitBytecodeType(declaration.name(), fields);
    context.builder().type(type);
    return null;
  }
}