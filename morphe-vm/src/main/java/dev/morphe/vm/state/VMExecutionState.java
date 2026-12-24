package dev.morphe.vm.state;

/**
 * Represents the execution state of the Morphe virtual machine.
 *
 * <p>
 *  The execution state tracks whether the virtual machine is prepared to run,
 *  currently executing bytecode, waiting for input, or has finished execution.
 * </p>
 */
public enum VMExecutionState {

  /**
   * Indicates that the virtual machine is initialized and ready to begin execution.
   */
  READY,

  /**
   * Indicates that the virtual machine is currently executing bytecode instructions.
   */
  RUNNING,

  /**
   * Indicates that the virtual machine is paused, waiting for external input to proceed.
   */
  WAITING_FOR_INPUT,

  /**
   * Indicates that the virtual machine has finished execution and halted.
   */
  HALTED
}