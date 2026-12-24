package dev.morphe.engine.exception;

/**
 * Thrown to indicate that execution was attempted before compiling a program successfully.
 */
public final class NoCompiledProgramException extends RuntimeException {

  /**
   * Constructs a new no compiled program exception with a default detail message.
   */
  public NoCompiledProgramException() {
    super("No compiled program available");
  }
}