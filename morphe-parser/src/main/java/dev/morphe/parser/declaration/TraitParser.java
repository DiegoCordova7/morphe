package dev.morphe.parser.declaration;

import dev.morphe.ast.declaration.TraitDeclaration;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.IASTType;
import dev.morphe.ast.type.TraitType;
import dev.morphe.lexer.kind.IdentifierTokenKind;
import dev.morphe.lexer.kind.KeywordTokenKind;
import dev.morphe.lexer.kind.PunctuationTokenKind;
import dev.morphe.lexer.token.Token;
import dev.morphe.parser.AbstractParser;
import dev.morphe.parser.cursor.TokenCursor;
import dev.morphe.parser.source.SourceConverter;
import dev.morphe.parser.type.TypeParser;

import java.util.ArrayList;
import java.util.List;

/**
 * Parses trait declarations in Morphe source code.
 *
 * <p>
 *   Syntax: {@code trait Name { fieldName: Type, ... }}
 * </p>
 */
public final class TraitParser extends AbstractParser implements IDeclarationParser {

  /**
   * Creates a new trait parser with the specified token cursor.
   *
   * @param cursor the token cursor used to read source tokens
   */
  public TraitParser(TokenCursor cursor) {
    super(cursor);
  }

  /**
   * Parses a trait declaration from the current token position.
   *
   * @return the parsed trait declaration node
   */
  @Override
  public TraitDeclaration parse() {
    Token traitToken = consume(KeywordTokenKind.TRAIT);
    Token nameToken = consume(IdentifierTokenKind.IDENTIFIER);
    String traitName = nameToken.lexeme();
    consume(PunctuationTokenKind.LEFT_BRACE);
    List<TraitType.TraitField> fields = new ArrayList<>();
    while (!cursor.check(PunctuationTokenKind.RIGHT_BRACE)) {
      fields.add(parseField());
      consume(PunctuationTokenKind.SEMICOLON);
    }
    Token rightBrace = consume(PunctuationTokenKind.RIGHT_BRACE);
    SourceRange range = SourceConverter.toASTRange(traitToken, rightBrace);
    return new TraitDeclaration(range, traitName, fields);
  }

  /**
   * Parses a single field declaration within a trait.
   *
   * @return the parsed trait field
   */
  private TraitType.TraitField parseField() {
    Token nameToken = consume(IdentifierTokenKind.IDENTIFIER);
    consume(PunctuationTokenKind.COLON);
    IASTType type = new TypeParser(cursor).parse();
    return new TraitType.TraitField(nameToken.lexeme(), type);
  }
}