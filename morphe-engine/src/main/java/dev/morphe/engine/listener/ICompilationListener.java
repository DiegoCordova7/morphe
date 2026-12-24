package dev.morphe.engine.listener;

import dev.morphe.bytecode.program.BytecodeProgram;

/**
 * Represents a listener notified when compilation events occur.
 */
@FunctionalInterface
public interface ICompilationListener {

  /**
   * Invoked when compilation completes successfully.
   *
   * @param program the successfully compiled bytecode program
   */
  void onCompilationSuccess(BytecodeProgram program);
}