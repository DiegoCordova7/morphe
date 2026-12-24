package dev.morphe.engine;

import dev.morphe.engine.exception.NullOutputHandlerException;
import dev.morphe.vm.io.IVMIOHandler;

/**
 * Adapts an {@link IOutputHandler} to the virtual machine I/O handler interface.
 */
public final class VMIOAdapter implements IVMIOHandler {

  /**
   * The underlying output handler to wrap.
   */
  private final IOutputHandler outputHandler;

  /**
   * Creates a new VM I/O adapter using the specified output handler.
   *
   * @param outputHandler the output handler to wrap
   * @throws NullOutputHandlerException if {@code outputHandler} is {@code null}
   */
  public VMIOAdapter(IOutputHandler outputHandler) {
    if (outputHandler == null) throw new NullOutputHandlerException();
    this.outputHandler = outputHandler;
  }

  /**
   * Prints the specified output by delegating to the underlying output handler.
   *
   * @param output the output string to print
   */
  @Override
  public void print(String output) {
    outputHandler.print(output);
  }
}