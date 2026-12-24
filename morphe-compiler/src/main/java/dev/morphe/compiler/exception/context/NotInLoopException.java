package dev.morphe.compiler.exception.context;

/**
 * Thrown to indicate that a loop control operation (such as break or continue)
 * was attempted outside of any active loop construct.
 */
public final class NotInLoopException extends CompilerContextException {

  /**
   * Constructs a new not in loop exception with a default detail message.
   */
  public NotInLoopException() {
    super("Not currently inside a loop");
  }
}