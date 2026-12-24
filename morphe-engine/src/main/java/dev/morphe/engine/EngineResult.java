package dev.morphe.engine;

import dev.morphe.engine.exception.NullEngineErrorException;
import dev.morphe.engine.exception.NullEnginePhaseException;

/**
 * Represents the result of an Engine operation.
 *
 * @param <T> the type of value produced by the operation
 */
public final class EngineResult<T> {

  /**
   * The value produced by the successful operation, or {@code null} if failed.
   */
  private final T value;

  /**
   * The pipeline phase where the error occurred, or {@code null} if successful.
   */
  private final EnginePhase phase;

  /**
   * The error that caused the operation to fail, or {@code null} if successful.
   */
  private final Throwable error;

  /**
   * Creates a new engine result with the specified value, phase, and error.
   *
   * @param value the produced value
   * @param phase the pipeline phase where the error occurred
   * @param error the error that caused the failure
   */
  private EngineResult(T value, EnginePhase phase, Throwable error) {
    this.value = value;
    this.phase = phase;
    this.error = error;
  }

  /**
   * Creates a successful result.
   *
   * @param value the produced value
   * @param <T> the result value type
   * @return a successful result
   */
  public static <T> EngineResult<T> success(T value) {
    return new EngineResult<>(value, null, null);
  }

  /**
   * Creates a failed result.
   *
   * @param phase the pipeline phase where the error occurred
   * @param error the error that caused the failure
   * @param <T> the expected result value type
   * @return a failed result
   * @throws NullEnginePhaseException if {@code phase} is {@code null}
   * @throws NullEngineErrorException if {@code error} is {@code null}
   */
  public static <T> EngineResult<T> error(EnginePhase phase, Throwable error) {
    if (phase == null) throw new NullEnginePhaseException();
    if (error == null) throw new NullEngineErrorException();
    return new EngineResult<>(null, phase, error);
  }

  /**
   * Returns whether the operation completed successfully.
   *
   * @return {@code true} if successful; {@code false} otherwise
   */
  public boolean isSuccess() {
    return error == null;
  }

  /**
   * Returns the produced value.
   *
   * @return the result value, or {@code null} if the operation failed
   */
  public T value() {
    return value;
  }

  /**
   * Returns the phase where the operation failed.
   *
   * @return the error phase, or {@code null} if successful
   */
  public EnginePhase phase() {
    return phase;
  }

  /**
   * Returns the error that caused the operation to fail.
   *
   * @return the error, or {@code null} if successful
   */
  public Throwable error() {
    return error;
  }
}