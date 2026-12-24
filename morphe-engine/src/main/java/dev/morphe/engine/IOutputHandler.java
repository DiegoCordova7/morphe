package dev.morphe.engine;

/**
 * Represents a handler capable of receiving text output from the engine.
 */
public interface IOutputHandler {

  /**
   * Prints the specified text output.
   *
   * @param text the text to print
   */
  void print(String text);
}