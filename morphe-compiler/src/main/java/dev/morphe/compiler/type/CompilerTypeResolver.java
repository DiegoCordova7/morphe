package dev.morphe.compiler.type;

import dev.morphe.ast.type.*;
import dev.morphe.bytecode.type.*;
import dev.morphe.compiler.context.CompilerContext;
import dev.morphe.compiler.exception.type.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Resolves abstract syntax tree (AST) types into their corresponding bytecode type representations.
 */
public final class CompilerTypeResolver {

  /**
   * The compiler context containing semantic analysis information.
   */
  private final CompilerContext context;

  /**
   * Creates a new compiler type resolver with the specified compiler context.
   *
   * @param context the compiler context containing semantic analysis information
   * @throws NullCompilerTypeContextException if {@code context} is {@code null}
   */
  public CompilerTypeResolver(CompilerContext context) {
    if (context == null) throw new NullCompilerTypeContextException();
    this.context = context;
  }

  /**
   * Resolves the given AST type into its corresponding {@link IBytecodeType}.
   *
   * @param type the AST type to resolve
   * @return the resolved bytecode type
   * @throws NullASTTypeException if {@code type} is {@code null}
   * @throws NullTypeRepresentationException if {@code type} represents a null type
   * @throws ErrorTypeRepresentationException if {@code type} represents an error type
   * @throws UnresolvedNamedTypeException if a named type fails to resolve
   * @throws UnsupportedASTTypeException if an unsupported AST type is encountered
   */
  public IBytecodeType resolve(IASTType type) {
    if (type == null) throw new NullASTTypeException();
    IASTType resolved = context.semantic().resolver().resolve(type);
    if (resolved instanceof PrimitiveType primitive) return resolvePrimitive(primitive);
    if (resolved instanceof NullType) throw new NullTypeRepresentationException();
    if (resolved instanceof ArrayType array) return resolveArray(array);
    if (resolved instanceof TraitType trait) return resolveTrait(trait);
    if (resolved instanceof CompositeType composite) return resolveComposite(composite);
    if (resolved instanceof AnonymousCompositeType anonymous) return resolveAnonymousComposite(anonymous);
    if (resolved instanceof FunctionType function) return resolveFunction(function);
    if (resolved instanceof ErrorType error) throw new ErrorTypeRepresentationException(error.errorKind());
    if (resolved instanceof NamedType named) throw new UnresolvedNamedTypeException(named.name());
    throw new UnsupportedASTTypeException(resolved.getClass().getName());
  }

  /**
   * Resolves a primitive AST type into its bytecode primitive counterpart.
   *
   * @param type the primitive AST type
   * @return the corresponding bytecode primitive or void type
   */
  private IBytecodeType resolvePrimitive(PrimitiveType type) {
    return switch (type) {
      case INTEGER -> PrimitiveBytecodeType.INTEGER;
      case DOUBLE -> PrimitiveBytecodeType.DOUBLE;
      case BOOLEAN -> PrimitiveBytecodeType.BOOLEAN;
      case STRING -> PrimitiveBytecodeType.STRING;
      case VOID -> VoidBytecodeType.INSTANCE;
    };
  }

  /**
   * Resolves an array AST type into an {@link ArrayBytecodeType}.
   *
   * @param type the array AST type
   * @return the resolved array bytecode type
   */
  private IBytecodeType resolveArray(ArrayType type) {
    return new ArrayBytecodeType(resolve(type.elementType()));
  }

  /**
   * Resolves a trait AST type into a {@link TraitBytecodeType}.
   *
   * @param type the trait AST type
   * @return the resolved trait bytecode type
   */
  private IBytecodeType resolveTrait(TraitType type) {
    List<TraitBytecodeType.TraitBytecodeField> bytecodeFields = new ArrayList<>(type.fields().size());
    for (TraitType.TraitField field : type.fields()) {
      bytecodeFields.add(new TraitBytecodeType.TraitBytecodeField(field.name(), resolve(field.type())));
    }
    return new TraitBytecodeType(type.name(), bytecodeFields);
  }

  /**
   * Resolves a composite AST type into a {@link CompositeBytecodeType}.
   *
   * @param type the composite AST type
   * @return the resolved composite bytecode type
   */
  private IBytecodeType resolveComposite(CompositeType type) {
    return resolveCompositeFields(type.name(), type.fields());
  }

  /**
   * Resolves an anonymous composite AST type into a {@link CompositeBytecodeType}.
   *
   * @param type the anonymous composite AST type
   * @return the resolved composite bytecode type
   */
  private IBytecodeType resolveAnonymousComposite(AnonymousCompositeType type) {
    return resolveCompositeFields("$anonymous", type.fields());
  }

  /**
   * Resolves composite type fields into bytecode field representations.
   *
   * @param name the name of the composite type
   * @param astFields the list of AST composite fields
   * @return the resolved composite bytecode type containing the converted fields
   */
  private IBytecodeType resolveCompositeFields(String name, List<CompositeType.CompositeField> astFields) {
    List<CompositeBytecodeType.CompositeBytecodeField> bytecodeFields = new ArrayList<>(astFields.size());
    for (CompositeType.CompositeField field : astFields) {
      bytecodeFields.add(new CompositeBytecodeType.CompositeBytecodeField(field.name(), resolve(field.type())));
    }
    return new CompositeBytecodeType(name, bytecodeFields);
  }

  /**
   * Resolves a function AST type into a {@link FunctionBytecodeType}.
   *
   * @param type the function AST type
   * @return the resolved function bytecode type
   */
  private IBytecodeType resolveFunction(FunctionType type) {
    List<IBytecodeType> parameterTypes = new ArrayList<>(type.parameterTypes().size());
    for (IASTType parameterType : type.parameterTypes()) parameterTypes.add(resolve(parameterType));
    return new FunctionBytecodeType(parameterTypes, resolve(type.returnType()));
  }
}