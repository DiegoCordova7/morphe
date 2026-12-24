package dev.morphe.compiler.constant;

import dev.morphe.bytecode.constants.*;
import dev.morphe.compiler.exception.resolution.UnsupportedLiteralException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompilerConstantResolverTest {

  @Test
  void shouldResolveIntegerConstant() {
    IConstant constant = CompilerConstantResolver.resolve(42);
    assertInstanceOf(IntegerConstant.class, constant);
  }

  @Test
  void shouldResolveDoubleConstant() {
    IConstant constant = CompilerConstantResolver.resolve(3.14);
    assertInstanceOf(DoubleConstant.class, constant);
  }

  @Test
  void shouldResolveBooleanConstant() {
    IConstant constant = CompilerConstantResolver.resolve(true);
    assertInstanceOf(BooleanConstant.class, constant);
  }

  @Test
  void shouldResolveStringConstant() {
    IConstant constant = CompilerConstantResolver.resolve("hello");
    assertInstanceOf(StringConstant.class, constant);
  }

  @Test
  void shouldRejectUnsupportedLiteralType() {
    assertThrows(UnsupportedLiteralException.class, () -> CompilerConstantResolver.resolve(new Object()));
  }
}