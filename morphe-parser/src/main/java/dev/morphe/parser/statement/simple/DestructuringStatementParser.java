package dev.morphe.parser.statement.simple;

import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.DestructuringStatement;
import dev.morphe.ast.statement.IStatement;
import dev.morphe.lexer.kind.IdentifierTokenKind;
import dev.morphe.lexer.kind.OperatorTokenKind;
import dev.morphe.lexer.kind.PunctuationTokenKind;
import dev.morphe.lexer.token.Token;
import dev.morphe.parser.AbstractParser;
import dev.morphe.parser.cursor.TokenCursor;
import dev.morphe.parser.expression.ExpressionParser;
import dev.morphe.parser.source.SourceConverter;
import dev.morphe.parser.statement.IStatementParser;

import java.util.ArrayList;
import java.util.List;

/**
 * Parses destructuring statements.
 *
 * <p>A destructuring statement consists of a type name, a set of field bindings
 * enclosed in braces, an assignment operator, a target expression, and a terminating semicolon.
 * For example: {@code City { name: cityName } = city;}
 * </p>
 */
public final class DestructuringStatementParser extends AbstractParser implements IStatementParser {

  /**
   * Creates a destructuring statement parser using the specified token cursor.
   *
   * @param cursor the token cursor used to read the source tokens
   */
  public DestructuringStatementParser(TokenCursor cursor) {
    super(cursor);
  }

  /**
   * Parses a destructuring statement from the current token.
   *
   * @return the parsed destructuring statement
   */
  @Override
  public IStatement parse() {
    Token startToken = cursor.current();
    Token typeToken = consume(IdentifierTokenKind.IDENTIFIER);
    String typeName = typeToken.lexeme();
    consume(PunctuationTokenKind.LEFT_BRACE);
    List<DestructuringStatement.FieldBinding> bindings = new ArrayList<>();
    if (!cursor.check(PunctuationTokenKind.RIGHT_BRACE)) {
      do {
        Token fieldToken = consume(IdentifierTokenKind.IDENTIFIER);
        String fieldName = fieldToken.lexeme();
        consume(PunctuationTokenKind.COLON);
        Token varToken = consume(IdentifierTokenKind.IDENTIFIER);
        String variableName = varToken.lexeme();
        bindings.add(new DestructuringStatement.FieldBinding(fieldName, variableName));
        if (cursor.check(PunctuationTokenKind.SEMICOLON)) cursor.advance();
        else if (cursor.check(PunctuationTokenKind.COMMA)) cursor.advance();
        else break;
      } while (!cursor.check(PunctuationTokenKind.RIGHT_BRACE) && !cursor.isAtEnd());
    }
    consume(PunctuationTokenKind.RIGHT_BRACE);
    consume(OperatorTokenKind.ASSIGN);
    IExpression expression = new ExpressionParser(cursor).parse();
    Token end = consume(PunctuationTokenKind.SEMICOLON);
    SourceRange range = new SourceRange(
        SourceConverter.toASTPosition(startToken.span().start()),
        SourceConverter.toASTPosition(end.span().end())
    );
    return new DestructuringStatement(range, typeName, bindings, expression);
  }
}