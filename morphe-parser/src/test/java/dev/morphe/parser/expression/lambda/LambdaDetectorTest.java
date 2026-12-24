package dev.morphe.parser.expression.lambda;

import dev.morphe.ast.expression.LambdaExpression;
import dev.morphe.parser.AParserTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LambdaDetectorTest extends AParserTest {

  @Test
  void recognizesLambdaWithoutParameters() {
    assertTrue(
        LambdaDetector.starts(cursor("() -> 42"))
    );
  }

  @Test
  void recognizesLambdaWithOneParameter() {
    assertTrue(
        LambdaDetector.starts(cursor("(x : Integer) -> x"))
    );
  }

  @Test
  void recognizesLambdaWithMultipleParameters() {
    assertTrue(
        LambdaDetector.starts(cursor("(a : Integer, b : Integer) -> a + b"))
    );
  }

  @Test
  void recognizesLambdaWithNamedTypeParameter() {
    assertTrue(
        LambdaDetector.starts(cursor("(person : Person) -> person.name"))
    );
  }

  @Test
  void recognizesLambdaWithArrayParameter() {
    assertTrue(
        LambdaDetector.starts(
            cursor("(values : Integer[]) -> values")
        )
    );
  }

  @Test
  void recognizesLambdaWithNestedArrayParameter() {
    assertTrue(
        LambdaDetector.starts(
            cursor("(values : Integer[][]) -> values")
        )
    );
  }

  @Test
  void recognizesLambdaWithNamedArrayParameter() {
    assertTrue(
        LambdaDetector.starts(
            cursor("(people : Person[]) -> people")
        )
    );
  }

  @Test
  void rejectsGroupingExpression() {
    assertFalse(
        LambdaDetector.starts(cursor("(42 + 10)"))
    );
  }

  @Test
  void rejectsIncompleteLambda() {
    assertFalse(
        LambdaDetector.starts(cursor("(x : Integer)"))
    );
  }

  @Test
  void rejectsMissingParameterName() {
    assertFalse(
        LambdaDetector.starts(cursor("(Integer) -> 42"))
    );
  }

  @Test
  void rejectsMissingArrow() {
    assertFalse(
        LambdaDetector.starts(cursor("(x : Integer) 42"))
    );
  }

  @Test
  void rejectsMissingClosingParenthesis() {
    assertFalse(
        LambdaDetector.starts(cursor("(x : Integer -> x"))
    );
  }

  @Test
  void rejectsNonParenthesizedExpression() {
    assertFalse(
        LambdaDetector.starts(cursor("42"))
    );
  }

  @Test
  void rejectsTrailingComma() {
    assertFalse(
        LambdaDetector.starts(
            cursor("(x : Integer,) -> x")
        )
    );
  }

  @Test
  void preservesSourceRange() {
    LambdaExpression lambda = assertInstanceOf(
        LambdaExpression.class,
        new LambdaExpressionParser(
            cursor("(x : Integer) -> x")
        ).parse()
    );
    assertEquals(0, lambda.range().start().offset());
    assertEquals(18, lambda.range().end().offset());
  }
}