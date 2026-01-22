package com.springboot.template.exception;

import com.springboot.template.observability.RequestId;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
  public ResponseEntity<ApiError> handleValidation(Exception ex, HttpServletRequest request) {
    String requestId = RequestId.current();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(ApiError.of("BAD_REQUEST", "Validation failed", request.getRequestURI(), requestId));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest request) {
    String requestId = RequestId.current();
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(ApiError.of("INTERNAL_ERROR", "Unexpected error", request.getRequestURI(), requestId));
  }
}
