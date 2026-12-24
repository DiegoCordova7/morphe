package dev.morphe.compiler.visitors.expression;

import dev.morphe.ast.expression.CompositeInstanceExpression;
import dev.morphe.ast.type.IASTType;
import dev.morphe.bytecode.builder.BytecodeBuilder;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.instructions.opcodes.CompositeOpCode;
import dev.morphe.bytecode.instructions.opcodes.StackOpCode;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.compiler.context.CompilerFunctionContext;
import dev.morphe.compiler.exception.expression.MissingFieldInitializerException;
import dev.morphe.compiler.exception.expression.NonCompositeTypeException;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.exception.visitor.NullExpressionVisitorException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.CompilerExpressionVisitor;
import dev.morphe.semantic.result.ExpressionResult;

import java.util.List;

/**
 * Compiles composite instance creation expressions into bytecode instructions,
 * evaluating field initializers, applying structural projections if necessary,
 * and emitting composite allocation opcodes.
 */
public final class CompositeInstanceExpressionCompiler {

  /**
   * The expression visitor used to compile field initializer expressions.
   */
  private final CompilerExpressionVisitor expressionVisitor;

  /**
   * The compiler type resolver used to resolve composite types.
   */
  private final CompilerTypeResolver typeResolver;

  /**
   * Creates a new composite instance expression compiler with the specified expression visitor and type resolver.
   *
   * @param expressionVisitor the expression visitor used to compile field initializer expressions
   * @param typeResolver the compiler type resolver used to resolve composite types
   * @throws NullExpressionVisitorException if {@code expressionVisitor} is {@code null}
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompositeInstanceExpressionCompiler(CompilerExpressionVisitor expressionVisitor, CompilerTypeResolver typeResolver) {
    if (expressionVisitor == null) throw new NullExpressionVisitorException();
    if (typeResolver == null) throw new NullTypeResolverException();
    this.expressionVisitor = expressionVisitor;
    this.typeResolver = typeResolver;
  }

  /**
   * Compiles the specified composite instance expression within the given function context.
   *
   * @param expression the composite instance expression to compile
   * @param context the function compilation context
   * @return {@code null} upon successful compilation
   */
  public Void compile(CompositeInstanceExpression expression, CompilerFunctionContext context) {
    BytecodeBuilder builder = context.compiler().builder();
    CompositeBytecodeType type = resolveCompositeType(expression, context);
    int typeIndex = builder.type(type);
    for (CompositeBytecodeType.CompositeBytecodeField field : type.fields()) {
      CompositeInstanceExpression.FieldInitializer initializer = findInitializer(expression, field.name());
      ExpressionResult result = context.compiler().semantic().expressionResult(initializer.value());
      IASTType providedAstType = result.type();
      IBytecodeType expectedBytecodeType = field.type();
      IBytecodeType providedBytecodeType = typeResolver.resolve(providedAstType);
      initializer.value().accept(expressionVisitor, context);
      if (!expectedBytecodeType.equals(providedBytecodeType)
          && expectedBytecodeType instanceof CompositeBytecodeType targetComposite)
        emitStructuralProjection(builder, targetComposite);
    }

    builder.emit(CompositeOpCode.COMPOSITE_NEW, typeIndex);
    return null;
  }

  /**
   * Emits structural projection bytecode instructions to adapt a provided composite type
   * into a target composite bytecode type.
   *
   * @param builder the bytecode builder
   * @param targetComposite the target composite bytecode type
   */
  private void emitStructuralProjection(BytecodeBuilder builder, CompositeBytecodeType targetComposite) {
    List<CompositeBytecodeType.CompositeBytecodeField> targetFields = targetComposite.fields();
    int targetTypeIndex = builder.type(targetComposite);
    for (int i = 0; i < targetFields.size(); i++) {
      CompositeBytecodeType.CompositeBytecodeField targetField = targetFields.get(i);
      if (i < targetFields.size() - 1) builder.emit(StackOpCode.DUP);
      int fieldIndex = builder.constant(new StringConstant(targetField.name()));
      builder.emit(CompositeOpCode.GET_FIELD, fieldIndex);
    }
    builder.emit(CompositeOpCode.COMPOSITE_NEW, targetTypeIndex);
  }

  /**
   * Resolves the composite bytecode type corresponding to the given composite instance expression.
   *
   * @param expression the composite instance expression
   * @param context the function compilation context
   * @return the resolved composite bytecode type
   * @throws NonCompositeTypeException if the expression does not resolve to a composite bytecode type
   */
  private CompositeBytecodeType resolveCompositeType(CompositeInstanceExpression expression, CompilerFunctionContext context) {
    ExpressionResult result = context.compiler()
        .semantic()
        .expressionResult(expression);
    IBytecodeType type = typeResolver.resolve(result.type());
    if (!(type instanceof CompositeBytecodeType composite)) throw new NonCompositeTypeException();
    return composite;
  }

  /**
   * Finds the field initializer corresponding to the specified field name within the given expression.
   *
   * @param expression the composite instance expression
   * @param fieldName the name of the field to find
   * @return the matching field initializer
   * @throws MissingFieldInitializerException if no initializer is found for the specified field name
   */
  private CompositeInstanceExpression.FieldInitializer findInitializer(CompositeInstanceExpression expression,
                                                                       String fieldName) {
    for (CompositeInstanceExpression.FieldInitializer initializer : expression.fields())
      if (initializer.name().equals(fieldName)) return initializer;
    throw new MissingFieldInitializerException(fieldName);
  }
}