package dev.morphe.engine;

/**
 * Represents an I/O handler specifically for the virtual machine.
 */
public interface IVMIOHandler {

  /**
   * Prints the specified virtual machine output.
   *
   * @param output the output string to print
   */
  void print(String output);
}