package dev.morphe.api.exception;

import dev.morphe.api.dto.ExecutionResultDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for the Morphe REST API.
 *
 * <p>
 *  Prevents unhandled errors from returning Spring's default error page
 *  and guarantees the frontend always receives a consistent JSON response shape.
 * </p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Handles validation errors thrown when method arguments are invalid.
   *
   * @param ex the validation exception caught
   * @return a response entity containing the standardized error DTO with a bad request status
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ExecutionResultDto> handleValidationError(MethodArgumentNotValidException ex) {
    String message = ex.getBindingResult()
        .getFieldErrors()
        .stream()
        .findFirst()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .orElse("Invalid request");
    return ResponseEntity.badRequest().body(new ExecutionResultDto(false, null, message, null, null));
  }

  /**
   * Handles any unexpected general exceptions thrown across controllers or services.
   *
   * @param ex the unexpected exception caught
   * @return a response entity containing the standardized internal server error DTO
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ExecutionResultDto> handleUnexpectedError(Exception ex) {
    return ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(new ExecutionResultDto(false, null, "Internal server error", null, null));
  }
}