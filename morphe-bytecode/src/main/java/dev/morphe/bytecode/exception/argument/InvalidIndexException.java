package dev.morphe.bytecode.exception.argument;

/**
 * Thrown when an index is outside the bounds of a bytecode table.
 */
public final class InvalidIndexException extends ArgumentException {

  /**
   * Creates an invalid index exception.
   *
   * @param table the name of the table being accessed
   * @param index the invalid index
   * @param size the size of the table
   */
  public InvalidIndexException(String table, int index, int size) {
    super("Invalid index for %s: %s (size: %s)", table, index, size);
  }
}