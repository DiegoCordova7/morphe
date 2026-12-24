package dev.morphe.engine;

/**
 * Represents a handler capable of providing input strings to the engine.
 */
public interface IInputHandler {

  /**
   * Retrieves an input string.
   *
   * @return the input string
   */
  String input();
}