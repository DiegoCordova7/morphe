package dev.morphe.semantic.result;

import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.symbol.SymbolKind;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariableResultTest {

  @Test
  void createsResultWithCorrectTypeAndKind() {
    VariableResult result = new VariableResult(PrimitiveType.INTEGER, SymbolKind.VARIABLE);
    assertEquals(PrimitiveType.INTEGER, result.type());
    assertEquals(SymbolKind.VARIABLE, result.kind());
  }
}