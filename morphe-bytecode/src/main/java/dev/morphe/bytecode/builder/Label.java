package dev.morphe.bytecode.builder;

/**
 * Represents a symbolic position in a bytecode program.
 *
 * <p>
 * A label is created by a {@link BytecodeBuilder} and receives its
 * instruction position when it is marked. Until then, the label has no
 * associated instruction position.
 * </p>
 */
public final class Label {

  /**
   * The instruction position assigned to this label, or {@code null} if unmarked.
   */
  private Integer position;

  /**
   * Constructs a new unmarked label.
   */
  public Label() {}

  /**
   * Returns whether this label has been assigned an instruction position.
   *
   * @return {@code true} if the label is marked; {@code false} otherwise
   */
  boolean isMarked() {
    return position != null;
  }

  /**
   * Marks this label at the specified instruction position.
   *
   * @param position the instruction position assigned to this label
   */
  void mark(int position) {
    this.position = position;
  }

  /**
   * Returns the instruction position assigned to this label.
   *
   * @return the instruction position, or {@code null} if the label is not marked
   */
  Integer position() {
    return position;
  }
}