package dev.morphe.parser.declaration;

import dev.morphe.ast.declaration.TraitDeclaration;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.type.ArrayType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.ast.type.TraitType;
import dev.morphe.parser.AParserTest;
import dev.morphe.parser.exception.argument.NullArgumentException;
import dev.morphe.parser.exception.syntax.UnexpectedTokenException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TraitParserTest extends AParserTest {

  @Test
  void parsesTraitDeclaration() {
    TraitDeclaration declaration = new TraitParser(
        cursor("""
            trait Named {
                name : String;
                age : Integer;
            }
            """)
    ).parse();
    assertEquals("Named", declaration.name());
    assertEquals(2, declaration.fields().size());
    TraitType.TraitField name = declaration.fields().get(0);
    TraitType.TraitField age = declaration.fields().get(1);
    assertEquals("name", name.name());
    assertEquals(PrimitiveType.STRING, name.type());
    assertEquals("age", age.name());
    assertEquals(PrimitiveType.INTEGER, age.type());
  }

  @Test
  void parsesTraitWithoutFields() {
    TraitDeclaration declaration = new TraitParser(
        cursor("""
            trait Empty {
            }
            """)
    ).parse();
    assertEquals("Empty", declaration.name());
    assertEquals(List.of(), declaration.fields());
  }

  @Test
  void parsesArrayField() {
    TraitDeclaration declaration = new TraitParser(
        cursor("""
            trait ArrayTrait {
                values : Integer[][];
            }
            """)
    ).parse();
    TraitType.TraitField field = declaration.fields().get(0);
    assertEquals("values", field.name());
    ArrayType outer = assertInstanceOf(ArrayType.class, field.type());
    ArrayType inner = assertInstanceOf(ArrayType.class, outer.elementType());
    assertEquals(PrimitiveType.INTEGER, inner.elementType());
  }

  @Test
  void parsesMultipleFieldsInDeclarationOrder() {
    TraitDeclaration declaration = new TraitParser(
        cursor("""
            trait User {
                name : String;
                age : Integer;
                active : Boolean;
            }
            """)
    ).parse();
    assertEquals(
        List.of("name", "age", "active"),
        declaration.fields().stream()
            .map(TraitType.TraitField::name)
            .toList()
    );
  }

  @Test
  void storesSourceRange() {
    TraitDeclaration declaration = new TraitParser(
        cursor("trait Named { name : String; }")
    ).parse();
    SourceRange range = declaration.range();
    assertEquals(0, range.start().offset());
    assertEquals(30, range.end().offset());
  }

  @Test
  void rejectsNullCursor() {
    assertThrows(NullArgumentException.class, () -> new TraitParser(null));
  }

  @Test
  void rejectsMissingTraitKeyword() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("Named { name : String; }")).parse()
    );
  }

  @Test
  void rejectsMissingName() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait { name : String; }")).parse()
    );
  }

  @Test
  void rejectsMissingOpeningBrace() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named name : String; }")).parse()
    );
  }

  @Test
  void rejectsMissingFieldName() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named { : String; }")).parse()
    );
  }

  @Test
  void rejectsMissingColon() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named { name String; }")).parse()
    );
  }

  @Test
  void rejectsMissingFieldType() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named { name : ; }")).parse()
    );
  }

  @Test
  void rejectsMissingSemicolon() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named { name : String }")).parse()
    );
  }

  @Test
  void rejectsMissingClosingBrace() {
    assertThrows(UnexpectedTokenException.class, () -> new TraitParser(
        cursor("trait Named { name : String;")).parse()
    );
  }
}