package dev.morphe.api.service;

import dev.morphe.api.dto.ExecutionResultDto;
import dev.morphe.api.exception.MorpheExecutionLimitException;
import dev.morphe.api.io.WebIOHandler;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.engine.Engine;
import dev.morphe.engine.EngineResult;
import dev.morphe.vm.exception.argument.NullArgumentException;
import dev.morphe.vm.state.VMExecutionState;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.function.Supplier;

/**
 * Core execution service for Morphe source code.
 *
 * <p>Manages asynchronous code compilation, VM execution cycles, timeout guards,
 * and multi-step interactive inputs coordinated via {@link SessionManager}.</p>
 */
@Service
public final class MorpheExecutionService {

  /**
   * Represents an isolated execution session holding its specific compiler engine
   * and I/O buffer handler.
   *
   * @param engine the compiler engine instance for the session
   * @param ioHandler the web I/O handler buffer for execution logs
   */
  public record ExecutionSession(Engine engine, WebIOHandler ioHandler) {

    /**
     * Creates an execution session instance, validating its arguments.
     *
     * @param engine the compiler engine instance
     * @param ioHandler the web I/O handler buffer
     * @throws NullArgumentException if {@code engine} or {@code ioHandler} is {@code null}
     */
    public ExecutionSession {
      if (engine == null) throw new NullArgumentException("engine");
      if (ioHandler == null) throw new NullArgumentException("ioHandler");
    }
  }

  /**
   * The session manager for tracking active execution sessions.
   */
  private final SessionManager sessionManager;

  /**
   * The executor service handling asynchronous code execution tasks.
   */
  private final ExecutorService executorService;

  /**
   * The maximum allowed execution timeout in seconds.
   */
  private final int timeoutSeconds;

  /**
   * The maximum number of output lines allowed per execution.
   */
  private final int maxOutputLines;

  /**
   * Creates a new Morphe execution service.
   *
   * @param sessionManager the session manager for tracking active executions
   * @param morpheExecutorService the executor service for asynchronous tasks
   * @param timeoutSeconds the maximum execution timeout in seconds
   * @param maxOutputLines the maximum number of output lines allowed
   */
  public MorpheExecutionService(
      SessionManager sessionManager,
      ExecutorService morpheExecutorService,
      @Value("${morphe.execution.timeout-seconds:5}") int timeoutSeconds,
      @Value("${morphe.execution.max-output-lines:500}") int maxOutputLines) {
    this.sessionManager = sessionManager;
    this.executorService = morpheExecutorService;
    this.timeoutSeconds = timeoutSeconds;
    this.maxOutputLines = maxOutputLines;
  }

  /**
   * Compiles and initiates a new execution session for a source code snippet.
   *
   * @param sourceCode the Morphe source code string
   * @return the initial execution result DTO
   */
  public ExecutionResultDto executeCode(String sourceCode) {
    String sessionId = UUID.randomUUID().toString();
    WebIOHandler handler = new WebIOHandler(maxOutputLines);
    Engine engine = new Engine(sourceCode, handler);
    ExecutionSession session = new ExecutionSession(engine, handler);
    sessionManager.save(sessionId, session);
    Future<ExecutionResultDto> task = executorService.submit(() -> executeInternal(sessionId, session));
    return handleTaskExecution(task, sessionId, session);
  }

  /**
   * Resumes an existing paused session by injecting user input into the VM stream.
   *
   * @param sessionId the active execution session identifier
   * @param input the input value provided by the user
   * @return the updated execution result DTO
   */
  public ExecutionResultDto provideInput(String sessionId, String input) {
    ExecutionSession session = sessionManager.get(sessionId);
    if (session == null) {
      return new ExecutionResultDto(false, null, "Execution session not found", null, null);
    }
    Future<ExecutionResultDto> task = executorService.submit(() -> provideInputInternal(sessionId, session, input));
    return handleTaskExecution(task, sessionId, session);
  }

  /**
   * Executes code compilation and initial VM run safely within error handling boundaries.
   *
   * @param sessionId the unique session identifier
   * @param session the execution session
   * @return the execution result DTO
   */
  private ExecutionResultDto executeInternal(String sessionId, ExecutionSession session) {
    return handleExecutionSafely(sessionId, session, () -> {
      EngineResult<BytecodeProgram> compilation = session.engine().compile();
      if (!compilation.isSuccess()) {
        sessionManager.remove(sessionId);
        return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), compilation.error().getMessage(), null, null);
      }
      EngineResult<Void> execution = session.engine().execute();
      return createExecutionResult(sessionId, session, execution);
    });
  }

  /**
   * Resumes VM execution with user input safely within error handling boundaries.
   *
   * @param sessionId the unique session identifier
   * @param session the execution session
   * @param input the user input string
   * @return the execution result DTO
   */
  private ExecutionResultDto provideInputInternal(String sessionId, ExecutionSession session, String input) {
    return handleExecutionSafely(sessionId, session, () -> {
      EngineResult<Void> result = session.engine().provideInput(input);
      return createExecutionResult(sessionId, session, result);
    });
  }

  /**
   * Executes a task supplier safely, intercepting known execution limits and unexpected errors.
   *
   * @param sessionId the unique session identifier
   * @param session the execution session
   * @param action the execution action supplier
   * @return the resulting DTO
   */
  private ExecutionResultDto handleExecutionSafely(String sessionId, ExecutionSession session, Supplier<ExecutionResultDto> action) {
    try {
      return action.get();
    } catch (MorpheExecutionLimitException e) {
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), e.getMessage(), null, null);
    } catch (StackOverflowError e) {
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), "Stack overflow (infinite recursion?)", null, null);
    } catch (Throwable t) {
      t.printStackTrace();
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), "Unexpected error during execution", null, null);
    }
  }

  /**
   * Creates an execution result DTO based on the outcome of the engine execution.
   *
   * @param sessionId the unique session identifier
   * @param session the execution session
   * @param execution the engine execution result
   * @return the populated execution result DTO
   */
  private ExecutionResultDto createExecutionResult(String sessionId, ExecutionSession session, EngineResult<Void> execution) {
    List<String> incrementalOutput = session.ioHandler().flushOutputLog();
    if (!execution.isSuccess()) {
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, incrementalOutput, execution.error().getMessage(), null, null);
    }
    VMExecutionState state = session.engine().state();
    if (state == VMExecutionState.HALTED) {
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(true, incrementalOutput, null, VMExecutionState.HALTED, null);
    }
    return new ExecutionResultDto(true, incrementalOutput, null, state, sessionId);
  }

  /**
   * Handles task execution timeouts, interruptions, and future exceptions.
   *
   * @param task the future asynchronous task
   * @param sessionId the unique session identifier
   * @param session the execution session
   * @return the execution result DTO
   */
  private ExecutionResultDto handleTaskExecution(Future<ExecutionResultDto> task, String sessionId, ExecutionSession session) {
    try {
      return task.get(timeoutSeconds, TimeUnit.SECONDS);
    } catch (TimeoutException e) {
      task.cancel(true);
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(
          false, session.ioHandler().flushOutputLog(),
          "Execution timed out (" + timeoutSeconds + "s). Does your program have an infinite loop?", null, null
      );
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), "Execution was interrupted", null, null);
    } catch (ExecutionException e) {
      sessionManager.remove(sessionId);
      return new ExecutionResultDto(false, session.ioHandler().flushOutputLog(), "Internal error during execution", null, null);
    }
  }
}