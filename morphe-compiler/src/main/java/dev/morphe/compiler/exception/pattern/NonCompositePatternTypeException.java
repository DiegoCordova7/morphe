package dev.morphe.compiler.exception.pattern;

/**
 * Thrown to indicate that a pattern type name did not resolve to a valid composite bytecode type.
 */
public final class NonCompositePatternTypeException extends CompilerPatternException {

  /**
   * Constructs a new non-composite pattern type exception for the specified type name.
   *
   * @param typeName the name of the invalid pattern type
   */
  public NonCompositePatternTypeException(final String typeName) {
    super("Pattern type is not a composite type: %s", typeName);
  }
}