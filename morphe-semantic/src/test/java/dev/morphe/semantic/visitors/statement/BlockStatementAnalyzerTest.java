package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.BlockStatement;
import dev.morphe.ast.statement.ExpressionStatement;
import dev.morphe.ast.statement.VariableDeclarationStatement;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.expression.EmptyAttemptBodyException;
import dev.morphe.semantic.exception.expression.InvalidAttemptBodyException;
import dev.morphe.semantic.result.ExpressionResult;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.SemanticStatementVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlockStatementAnalyzerTest {

  private BlockStatementAnalyzer analyzer;
  private SemanticContext context;
  private SemanticExpressionVisitor exprVisitor;
  private SemanticStatementVisitor statementVisitor;
  private SourceRange dummyRange;

  @BeforeEach
  void setUp() {
    analyzer = new BlockStatementAnalyzer();
    context = new SemanticContext();
    exprVisitor = new SemanticExpressionVisitor();
    statementVisitor = new SemanticStatementVisitor(exprVisitor);
    dummyRange = new SourceRange(
        new SourcePosition(1, 1, 1),
        new SourcePosition(1, 1, 2)
    );
  }

  @Test
  void nullArgumentsThrowException() {
    BlockStatement emptyBlock = new BlockStatement(dummyRange, List.of());
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(null, context, statementVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyze(emptyBlock, null, statementVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyzeResult(null, context, exprVisitor, statementVisitor));
    assertThrows(NullSemanticArgumentException.class, () -> analyzer.analyzeResult(emptyBlock, null, exprVisitor, statementVisitor));
  }

  @Test
  void analyzeResultThrowsWhenEmpty() {
    BlockStatement emptyBlock = new BlockStatement(dummyRange, List.of());
    assertThrows(EmptyAttemptBodyException.class, () ->
        analyzer.analyzeResult(emptyBlock, context, exprVisitor, statementVisitor)
    );
  }

  @Test
  void analyzeResultThrowsWhenLastNotExpression() {
    VariableDeclarationStatement decl = new VariableDeclarationStatement(
        dummyRange, "x", PrimitiveType.INTEGER, false, new LiteralExpression(dummyRange, 5)
    );
    BlockStatement block = new BlockStatement(dummyRange, List.of(decl));
    assertThrows(InvalidAttemptBodyException.class, () ->
        analyzer.analyzeResult(block, context, exprVisitor, statementVisitor)
    );
  }

  @Test
  void analyzeResultReturnsFinalExpressionResult() {
    ExpressionStatement exprStmt = new ExpressionStatement(
        dummyRange, new LiteralExpression(dummyRange, 42)
    );
    BlockStatement block = new BlockStatement(dummyRange, List.of(exprStmt));
    ExpressionResult result = analyzer.analyzeResult(block, context, exprVisitor, statementVisitor);
    assertNotNull(result);
    assertEquals(PrimitiveType.INTEGER, result.type());
  }
}