package dev.morphe.semantic.exception.expression;

import dev.morphe.semantic.exception.SemanticException;

/**
 * Thrown when a requested field does not exist in a composite type.
 */
public final class FieldNotFoundException extends SemanticException {

  /**
   * Creates a field not found exception with the specified missing field name and composite type name.
   *
   * @param field the name of the field that was not found
   * @param name the name of the composite type being accessed
   */
  public FieldNotFoundException(String field, String name) {
    super("Field '" + field + "' does not exist in composite type '" + name + "'");
  }
}