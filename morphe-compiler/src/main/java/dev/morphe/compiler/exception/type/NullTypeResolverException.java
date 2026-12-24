package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that a required compiler type resolver parameter was unexpectedly {@code null}.
 */
public final class NullTypeResolverException extends CompilerTypeException {

  /**
   * Constructs a new null type resolver exception with a default detail message.
   */
  public NullTypeResolverException() {
    super("Type resolver cannot be null");
  }
}