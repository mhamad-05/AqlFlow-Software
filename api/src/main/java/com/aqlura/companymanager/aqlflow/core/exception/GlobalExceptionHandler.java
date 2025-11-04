// Provides centralized exception handling for the backend API.
package com.aqlura.companymanager.aqlflow.core.exception;

import com.aqlura.companymanager.aqlflow.project.exception.ProjectNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
// Captures domain and validation errors to format a consistent response body.
public class GlobalExceptionHandler {

    @ExceptionHandler(ProjectNotFoundException.class)
    // Handles missing project resources with a 404 response.
    public ResponseEntity<ApiError> handleProjectNotFound(ProjectNotFoundException ex, HttpServletRequest request) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request.getRequestURI(), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    // Collects validation errors and returns them in a readable list.
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.toList());
        return buildErrorResponse("Validation failed", HttpStatus.BAD_REQUEST, request.getRequestURI(), details);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    // Converts illegal argument issues into a user-facing bad request message.
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request.getRequestURI(), List.of());
    }

    @ExceptionHandler(Exception.class)
    // Provides a generic fallback for unexpected errors.
    public ResponseEntity<ApiError> handleUnexpected(Exception ex, HttpServletRequest request) {
        return buildErrorResponse("Unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR, request.getRequestURI(), List.of(ex.getMessage()));
    }

    private ResponseEntity<ApiError> buildErrorResponse(String message, HttpStatus status, String path, List<String> details) {
        // Builds the error payload with timestamp and metadata before sending it back.
        ApiError error = ApiError.builder()
                .timestamp(Instant.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(path)
                .details(details)
                .build();
        return ResponseEntity.status(status).body(error);
    }
}
