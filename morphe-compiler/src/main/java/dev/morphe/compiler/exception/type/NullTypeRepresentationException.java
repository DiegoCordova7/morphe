package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that an AST type represents a null type which has no bytecode representation.
 */
public final class NullTypeRepresentationException extends CompilerTypeException {

  /**
   * Constructs a new null type representation exception with a default detail message.
   */
  public NullTypeRepresentationException() {
    super("Null type has no bytecode representation");
  }
}