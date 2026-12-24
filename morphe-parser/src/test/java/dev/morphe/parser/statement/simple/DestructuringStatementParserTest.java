package dev.morphe.parser.statement.simple;

import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.lexer.kind.IdentifierTokenKind;
import dev.morphe.lexer.kind.OperatorTokenKind;
import dev.morphe.lexer.kind.PunctuationTokenKind;
import dev.morphe.lexer.kind.SpecialTokenKind;
import dev.morphe.lexer.source.SourcePosition;
import dev.morphe.lexer.source.SourceSpan;
import dev.morphe.lexer.token.Token;
import dev.morphe.parser.cursor.TokenCursor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DestructuringStatementParserTest {

  private SourceSpan Span() {
    SourcePosition startPos = new SourcePosition(1, 1, 1);
    SourcePosition endPos = new SourcePosition(1, 20, 19);
    return new SourceSpan(startPos, endPos);
  }

  @Test
  void shouldParseDestructuringStatementWithSingleField() {
    List<Token> tokens = List.of(
        new Token(IdentifierTokenKind.IDENTIFIER, "City", Span()),
        new Token(PunctuationTokenKind.LEFT_BRACE, "{", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "name", Span()),
        new Token(PunctuationTokenKind.COLON, ":", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "cityName", Span()),
        new Token(PunctuationTokenKind.RIGHT_BRACE, "}", Span()),
        new Token(OperatorTokenKind.ASSIGN, "=", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "city", Span()),
        new Token(PunctuationTokenKind.SEMICOLON, ";", Span()),
        new Token(SpecialTokenKind.EOF, "", Span())
    );
    TokenCursor cursor = new TokenCursor(tokens);
    DestructuringStatementParser parser = new DestructuringStatementParser(cursor);
    DestructuringStatement statement = (DestructuringStatement) parser.parse();
    assertEquals("City", statement.typeName());
    assertEquals(1, statement.bindings().size());
    assertEquals("name", statement.bindings().get(0).fieldName());
    assertEquals("cityName", statement.bindings().get(0).variableName());
    assertInstanceOf(VariableExpression.class, statement.expression());
    assertEquals("city", ((VariableExpression) statement.expression()).name());
  }

  @Test
  void shouldParseDestructuringStatementWithMultipleFields() {
    List<Token> tokens = List.of(
        new Token(IdentifierTokenKind.IDENTIFIER, "User", Span()),
        new Token(PunctuationTokenKind.LEFT_BRACE, "{", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "name", Span()),
        new Token(PunctuationTokenKind.COLON, ":", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "n", Span()),
        new Token(PunctuationTokenKind.COMMA, ",", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "age", Span()),
        new Token(PunctuationTokenKind.COLON, ":", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "a", Span()),
        new Token(PunctuationTokenKind.RIGHT_BRACE, "}", Span()),
        new Token(OperatorTokenKind.ASSIGN, "=", Span()),
        new Token(IdentifierTokenKind.IDENTIFIER, "currentUser", Span()),
        new Token(PunctuationTokenKind.SEMICOLON, ";", Span()),
        new Token(SpecialTokenKind.EOF, "", Span())
    );
    TokenCursor cursor = new TokenCursor(tokens);
    DestructuringStatementParser parser = new DestructuringStatementParser(cursor);
    DestructuringStatement statement = (DestructuringStatement) parser.parse();
    assertEquals("User", statement.typeName());
    assertEquals(2, statement.bindings().size());
    assertEquals("name", statement.bindings().get(0).fieldName());
    assertEquals("n", statement.bindings().get(0).variableName());
    assertEquals("age", statement.bindings().get(1).fieldName());
    assertEquals("a", statement.bindings().get(1).variableName());
  }
}