package dev.morphe.compiler.exception.type;

/**
 * Thrown to indicate that an unsupported or unknown AST type implementation was encountered.
 */
public final class UnsupportedASTTypeException extends CompilerTypeException {

  /**
   * Constructs a new unsupported AST type exception for the given class name.
   *
   * @param className the fully qualified class name of the unsupported type
   */
  public UnsupportedASTTypeException(String className) {
    super("Unsupported AST type: %s", className);
  }
}