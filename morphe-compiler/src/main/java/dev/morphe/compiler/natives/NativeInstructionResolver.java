package dev.morphe.compiler.natives;

import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.compiler.exception.resolution.UnknownNativeFunctionException;

import static dev.morphe.bytecode.instructions.opcodes.IOOpCode.*;

/**
 * Resolves native function identifiers into their corresponding bytecode operation codes.
 */
public final class NativeInstructionResolver {

  /**
   * Resolves the given native function name into its corresponding {@link IOpCode}.
   *
   * @param name the name of the native function to resolve
   * @return the corresponding bytecode operation code
   * @throws UnknownNativeFunctionException if the native function name is unknown or unsupported
   */
  public IOpCode resolve(String name) {
    return switch (name) {
      case "print" -> PRINT;
      case "readInteger" -> INPUT_INTEGER;
      case "readDouble" -> INPUT_DOUBLE;
      case "readString" -> INPUT_STRING;
      case "readBoolean" -> INPUT_BOOLEAN;
      default -> throw new UnknownNativeFunctionException(name);
    };
  }
}