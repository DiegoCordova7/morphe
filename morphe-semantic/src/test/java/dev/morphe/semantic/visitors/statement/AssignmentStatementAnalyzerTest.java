package dev.morphe.semantic.visitors.statement;

import dev.morphe.ast.expression.LiteralExpression;
import dev.morphe.ast.expression.VariableExpression;
import dev.morphe.ast.operator.AssignmentOperator;
import dev.morphe.ast.source.SourcePosition;
import dev.morphe.ast.source.SourceRange;
import dev.morphe.ast.statement.AssignmentStatement;
import dev.morphe.ast.statement.VariableDeclarationStatement;
import dev.morphe.ast.type.ImmutableType;
import dev.morphe.ast.type.PrimitiveType;
import dev.morphe.semantic.exception.argument.NullSemanticArgumentException;
import dev.morphe.semantic.exception.statement.InvalidAssignmentTargetException;
import dev.morphe.semantic.visitors.SemanticExpressionVisitor;
import dev.morphe.semantic.visitors.context.SemanticContext;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AssignmentStatementAnalyzerTest {

  private final SourceRange dummyRange = new SourceRange(
      new SourcePosition(1, 1, 1),
      new SourcePosition(1, 1, 2)
  );

  @Test
  void throwsExceptionWhenTargetIsImmutable() {
    SemanticContext context = new SemanticContext();
    VariableDeclarationStatement decl = new VariableDeclarationStatement(
        dummyRange, "x", new ImmutableType(PrimitiveType.INTEGER), false, new LiteralExpression(dummyRange, 5)
    );
    new VariableDeclarationStatementAnalyzer().analyze(decl, context, new SemanticExpressionVisitor());
    AssignmentStatement assignment = new AssignmentStatement(
        dummyRange, new VariableExpression(dummyRange, "x"), AssignmentOperator.ASSIGN,
        new LiteralExpression(dummyRange, 10)
    );
    assertThrows(
        InvalidAssignmentTargetException.class,
        () -> new AssignmentStatementAnalyzer().analyze(assignment, context, new SemanticExpressionVisitor())
    );
  }

  @Test
  void throwsExceptionWhenTargetIsNonAssignableLiteral() {
    SemanticContext context = new SemanticContext();
    AssignmentStatement assignment = new AssignmentStatement(
        dummyRange, new LiteralExpression(dummyRange, "5"), AssignmentOperator.ASSIGN,
        new LiteralExpression(dummyRange, "10")
    );
    assertThrows(
        InvalidAssignmentTargetException.class,
        () -> new AssignmentStatementAnalyzer().analyze(assignment, context, new SemanticExpressionVisitor())
    );
  }

  @Test
  void nullArgumentsThrowException() {
    SemanticContext context = new SemanticContext();
    AssignmentStatement assignment = new AssignmentStatement(
        dummyRange, new LiteralExpression(dummyRange, "5"), AssignmentOperator.ASSIGN,
        new LiteralExpression(dummyRange, "10")
    );
    SemanticExpressionVisitor visitor = new SemanticExpressionVisitor();
    assertThrows(NullSemanticArgumentException.class, () -> new AssignmentStatementAnalyzer().analyze(null, context, visitor));
    assertThrows(NullSemanticArgumentException.class, () -> new AssignmentStatementAnalyzer().analyze(assignment, null, visitor));
  }
}