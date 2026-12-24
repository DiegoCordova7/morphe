package dev.morphe.semantic.type;

import dev.morphe.ast.operator.BinaryOperator;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.expression.InvalidBinaryOperandException;
import dev.morphe.semantic.symbol.SymbolTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryOperationResolverTest {

  private BinaryOperationResolver resolver;
  private TypeChecker checker;

  @BeforeEach
  void setUp() {
    resolver = new BinaryOperationResolver();
    checker = new TypeChecker(new SymbolTable());
  }

  @Test
  void resolvesAdditionWithIntegers() {
    IASTType result = resolver.resolve(BinaryOperator.ADD, PrimitiveType.INTEGER, PrimitiveType.INTEGER, checker);
    assertEquals(PrimitiveType.INTEGER, result);
  }

  @Test
  void resolvesAdditionWithDoubleAndInteger() {
    IASTType result = resolver.resolve(BinaryOperator.ADD, PrimitiveType.INTEGER, PrimitiveType.DOUBLE, checker);
    assertEquals(PrimitiveType.DOUBLE, result);
  }

  @Test
  void resolvesAdditionWithStringConcatenation() {
    IASTType result = resolver.resolve(BinaryOperator.ADD, PrimitiveType.STRING, PrimitiveType.INTEGER, checker);
    assertEquals(PrimitiveType.STRING, result);
  }

  @Test
  void throwsExceptionOnInvalidArithmeticOperands() {
    assertThrows(InvalidBinaryOperandException.class, () ->
        resolver.resolve(BinaryOperator.SUBTRACT, PrimitiveType.STRING, PrimitiveType.INTEGER, checker)
    );
  }

  @Test
  void resolvesLogicalOperation() {
    IASTType result = resolver.resolve(BinaryOperator.AND, PrimitiveType.BOOLEAN, PrimitiveType.BOOLEAN, checker);
    assertEquals(PrimitiveType.BOOLEAN, result);
  }

  @Test
  void throwsExceptionOnInvalidLogicalOperands() {
    assertThrows(InvalidBinaryOperandException.class, () ->
        resolver.resolve(BinaryOperator.OR, PrimitiveType.BOOLEAN, PrimitiveType.INTEGER, checker)
    );
  }

  @Test
  void resolvesEquality() {
    IASTType result = resolver.resolve(BinaryOperator.EQUAL, PrimitiveType.INTEGER, PrimitiveType.INTEGER, checker);
    assertEquals(PrimitiveType.BOOLEAN, result);
  }
}