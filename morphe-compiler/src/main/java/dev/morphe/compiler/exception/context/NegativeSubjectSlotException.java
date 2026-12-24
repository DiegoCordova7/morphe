package dev.morphe.compiler.exception.context;

/**
 * Thrown to indicate that a subject slot index was unexpectedly negative during pattern matching.
 */
public final class NegativeSubjectSlotException extends CompilerContextException {

  /**
   * Constructs a new negative subject slot exception with the specified invalid slot value.
   *
   * @param subjectSlot the invalid negative slot index
   */
  public NegativeSubjectSlotException(int subjectSlot) {
    super("Subject slot cannot be negative: " + subjectSlot);
  }
}