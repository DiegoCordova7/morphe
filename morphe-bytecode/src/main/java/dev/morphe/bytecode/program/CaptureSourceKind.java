package dev.morphe.bytecode.program;

/**
 * Identifies the source from which a captured value is obtained.
 *
 * <p>A capture may originate either from a local value belonging to the
 * current function or from a value that was previously captured by an
 * enclosing function.</p>
 */
public enum CaptureSourceKind {

  /**
   * Indicates that the captured value is obtained from a local value.
   */
  LOCAL,

  /**
   * Indicates that the captured value is obtained from an enclosing
   * function's captures.
   */
  CAPTURE
}