package dev.morphe.parser.statement.simple;

import dev.morphe.ast.expression.IExpression;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.ast.statement.IStatement;
import dev.morphe.lexer.kind.PunctuationTokenKind;
import dev.morphe.lexer.token.Token;
import dev.morphe.parser.AbstractParser;
import dev.morphe.parser.cursor.TokenCursor;
import dev.morphe.parser.expression.ExpressionParser;
import dev.morphe.parser.source.SourceConverter;
import dev.morphe.parser.statement.IStatementParser;

/**
 * Parses expression statements.
 *
 * <p>An expression statement evaluates an expression as a statement,
 * optionally followed by a statement-terminating semicolon.
 * </p>
 *
 * <p>The parser constructs the corresponding {@link ExpressionStatement}
 * node and manages its source range accordingly.</p>
 */
public final class ExpressionStatementParser extends AbstractParser implements IStatementParser {

  /**
   * Creates an expression statement parser using the specified token cursor.
   *
   * @param cursor the token cursor used to read the source tokens
   */
  public ExpressionStatementParser(TokenCursor cursor) {
    super(cursor);
  }

  /**
   * Parses an expression statement from the current parser position.
   *
   * <p>Consumes an expression and an optional trailing semicolon, calculating
   * the combined source range for the resulting statement node.
   * </p>
   *
   * @return the parsed expression statement
   */
  @Override
  public IStatement parse() {
    IExpression expression = new ExpressionParser(cursor).parse();
    SourceRange range;
    if (cursor.match(PunctuationTokenKind.SEMICOLON)) {
      Token semicolon = cursor.previous();
      range = new SourceRange(
          expression.range().start(),
          SourceConverter.toASTPosition(semicolon.span().end())
      );
    } else range = expression.range();
    return new ExpressionStatement(range, expression);
  }
}