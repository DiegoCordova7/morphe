package dev.morphe.ast.operator;

/**
 * Represents the assignment operators available in the Morphe language.
 *
 * <p>The operators include simple assignment and compound assignments,
 * which combine an arithmetic operation with assignment.
 * </p>
 */
public enum AssignmentOperator {
  /** Simple assignment operator ({@code =}). */
  ASSIGN,

  /** Addition assignment operator ({@code +=}). */
  ADD,

  /** Subtraction assignment operator ({@code -=}). */
  SUBTRACT,

  /** Multiplication assignment operator ({@code *=}). */
  MULTIPLY,

  /** Division assignment operator ({@code /=}). */
  DIVIDE,

  /** Modulo assignment operator ({@code %=}). */
  MODULO
}