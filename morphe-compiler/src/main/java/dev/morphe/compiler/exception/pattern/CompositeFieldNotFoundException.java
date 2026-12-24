package dev.morphe.compiler.exception.pattern;

/**
 * Thrown to indicate that a requested field was not found within a composite pattern type.
 */
public final class CompositeFieldNotFoundException extends CompilerPatternException {

  /**
   * Constructs a new composite field not found exception for the specified field name.
   *
   * @param fieldName the name of the missing field
   */
  public CompositeFieldNotFoundException(final String fieldName) {
    super("Field was not found in composite type: %s", fieldName);
  }
}