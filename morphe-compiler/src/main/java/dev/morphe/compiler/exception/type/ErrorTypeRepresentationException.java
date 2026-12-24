package dev.morphe.compiler.exception.type;

import dev.morphe.ast.type.ErrorType;

/**
 * Thrown to indicate that an error type has no valid bytecode representation.
 */
public final class ErrorTypeRepresentationException extends CompilerTypeException {

  /**
   * Constructs a new error type representation exception for the given error kind.
   *
   * @param errorKind the kind of the error type encountered
   */
  public ErrorTypeRepresentationException(Object errorKind) {
    super("Error type has no bytecode representation: %s", errorKind);
  }
}