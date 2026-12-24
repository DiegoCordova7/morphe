package dev.morphe.ast.operator;

/**
 * Represents the binary operators available in the Morphe language,
 * including arithmetic, relational, logical, and structural matching operators.
 */
public enum BinaryOperator {
  /** Addition operator ({@code +}). */
  ADD,

  /** Subtraction operator ({@code -}). */
  SUBTRACT,

  /** Multiplication operator ({@code *}). */
  MULTIPLY,

  /** Division operator ({@code /}). */
  DIVIDE,

  /** Modulo operator ({@code %}). */
  MODULO,

  /** Equality comparison operator ({@code ==}). */
  EQUAL,

  /** Inequality comparison operator ({@code !=}). */
  NOT_EQUAL,

  /** Structural matching operator ({@code ~=}). */
  STRUCT_MATCH,

  /** Trait check operator ({@code is}). */
  IS,

  /** Greater-than comparison operator ({@code >}). */
  GREATER,

  /** Greater-than-or-equal comparison operator ({@code >=}). */
  GREATER_OR_EQUAL,

  /** Less-than comparison operator ({@code <}). */
  LESS,

  /** Less-than-or-equal comparison operator ({@code <=}). */
  LESS_OR_EQUAL,

  /** Logical AND operator ({@code &&}). */
  AND,

  /** Logical OR operator ({@code ||}). */
  OR
}