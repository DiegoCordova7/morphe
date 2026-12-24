package dev.morphe.compiler.visitors;

import dev.morphe.ast.pattern.*;
import dev.morphe.ast.visitor.IPatternVisitor;
import dev.morphe.compiler.context.CompilerPatternContext;
import dev.morphe.compiler.exception.type.NullTypeResolverException;
import dev.morphe.compiler.type.CompilerTypeResolver;
import dev.morphe.compiler.visitors.pattern.*;

/**
 * Visits abstract syntax tree (AST) pattern nodes and dispatches them
 * to their respective pattern compilers during bytecode generation.
 */
public final class CompilerPatternVisitor implements IPatternVisitor<CompilerPatternContext> {

  /**
   * The compiler responsible for processing default (wildcard) patterns.
   */
  private final DefaultPatternCompiler defaultPattern;

  /**
   * The compiler responsible for processing literal patterns.
   */
  private final LiteralPatternCompiler literalPattern;

  /**
   * The compiler responsible for processing logical OR patterns.
   */
  private final OrPatternCompiler orPattern;

  /**
   * The compiler responsible for processing range patterns.
   */
  private final RangePatternCompiler rangePattern;

  /**
   * The compiler responsible for processing variable binding patterns.
   */
  private final VariablePatternCompiler variablePattern;

  /**
   * The compiler responsible for processing array patterns.
   */
  private final ArrayPatternCompiler arrayPattern;

  /**
   * The compiler responsible for processing composite structure patterns.
   */
  private final CompositePatternCompiler compositePattern;

  /**
   * Creates a new compiler pattern visitor with the specified type resolver.
   *
   * @param typeResolver the compiler type resolver used by pattern compilers
   * @throws NullTypeResolverException if {@code typeResolver} is {@code null}
   */
  public CompilerPatternVisitor(CompilerTypeResolver typeResolver) {
    if (typeResolver == null) throw new NullTypeResolverException();
    this.defaultPattern = new DefaultPatternCompiler();
    this.literalPattern = new LiteralPatternCompiler();
    this.orPattern = new OrPatternCompiler();
    this.rangePattern = new RangePatternCompiler();
    this.variablePattern = new VariablePatternCompiler();
    this.arrayPattern = new ArrayPatternCompiler();
    this.compositePattern = new CompositePatternCompiler(typeResolver);
  }

  /**
   * Visits a default (wildcard) pattern node.
   *
   * @param pattern the default pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(DefaultPattern pattern, CompilerPatternContext context) {
    return defaultPattern.compile(context);
  }

  /**
   * Visits a literal pattern node.
   *
   * @param pattern the literal pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(LiteralPattern pattern, CompilerPatternContext context) {
    return literalPattern.compile(pattern, context);
  }

  /**
   * Visits a logical OR pattern node.
   *
   * @param pattern the OR pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(OrPattern pattern, CompilerPatternContext context) {
    return orPattern.compile(pattern, context);
  }

  /**
   * Visits a range pattern node.
   *
   * @param pattern the range pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(RangePattern pattern, CompilerPatternContext context) {
    return rangePattern.compile(pattern, context);
  }

  /**
   * Visits a variable binding pattern node.
   *
   * @param pattern the variable pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(VariablePattern pattern, CompilerPatternContext context) {
    return variablePattern.compile(pattern, context);
  }

  /**
   * Visits an array pattern node.
   *
   * @param pattern the array pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(ArrayPattern pattern, CompilerPatternContext context) {
    return arrayPattern.compile(pattern, context);
  }

  /**
   * Visits a composite structure pattern node.
   *
   * @param pattern the composite pattern to visit
   * @param context the compiler pattern context
   * @return {@code null} upon completion
   */
  @Override
  public Void visit(CompositePattern pattern, CompilerPatternContext context) {
    return compositePattern.compile(pattern, context);
  }
}