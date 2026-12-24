package dev.morphe.compiler.natives;

import dev.morphe.bytecode.instructions.opcodes.IOpCode;
import dev.morphe.compiler.exception.resolution.UnknownNativeFunctionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static dev.morphe.bytecode.instructions.opcodes.IOOpCode.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NativeInstructionResolverATest {

  private NativeInstructionResolver resolver;

  @BeforeEach
  void setUp() {
    resolver = new NativeInstructionResolver();
  }

  @Test
  void shouldResolvePrintNative() {
    IOpCode opCode = resolver.resolve("print");
    assertEquals(PRINT, opCode);
  }

  @Test
  void shouldResolveReadIntegerNative() {
    IOpCode opCode = resolver.resolve("readInteger");
    assertEquals(INPUT_INTEGER, opCode);
  }

  @Test
  void shouldResolveReadDoubleNative() {
    IOpCode opCode = resolver.resolve("readDouble");
    assertEquals(INPUT_DOUBLE, opCode);
  }

  @Test
  void shouldResolveReadStringNative() {
    IOpCode opCode = resolver.resolve("readString");
    assertEquals(INPUT_STRING, opCode);
  }

  @Test
  void shouldResolveReadBooleanNative() {
    IOpCode opCode = resolver.resolve("readBoolean");
    assertEquals(INPUT_BOOLEAN, opCode);
  }

  @Test
  void shouldThrowWhenNativeFunctionIsUnknown() {
    assertThrows(UnknownNativeFunctionException.class, () -> resolver.resolve("invalidNative"));
  }
}