package com.lsg.payment.ingestor.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



    @RestControllerAdvice
    public class GlobalExceptionHandler {

        // 🔴 404 - Resource Not Found
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<Map<String, Object>> handleNotFound(
                ResourceNotFoundException ex,
                HttpServletRequest request) {

            Map<String, Object> response = new HashMap<>();
            response.put("timestamp", Instant.now());
            response.put("status", 404);
            response.put("error", ex.getMessage());
            response.put("path", request.getRequestURI());
            response.put("violations", Collections.emptyList());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        // 🟠 422 - Unprocessable (e.g., suspended account)
        @ExceptionHandler(UnprocessableException.class)
        public ResponseEntity<Map<String, Object>> handleUnprocessable(
                UnprocessableException ex,
                HttpServletRequest request) {

            Map<String, Object> response = new HashMap<>();
            response.put("timestamp", Instant.now());
            response.put("status", 422);
            response.put("error", ex.getMessage());
            response.put("path", request.getRequestURI());
            response.put("violations", Collections.emptyList());

            return ResponseEntity.unprocessableEntity().body(response);
        }

        // 🟡 400 - Validation Errors
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidation(
                MethodArgumentNotValidException ex,
                HttpServletRequest request) {

            List<Map<String, String>> violations = ex.getBindingResult()
                    .getFieldErrors()
                    .stream()
                    .map(err -> Map.of(
                            "field", err.getField(),
                            "message", err.getDefaultMessage()
                    ))
                    .toList();

            Map<String, Object> response = new HashMap<>();
            response.put("timestamp", Instant.now());
            response.put("status", 400);
            response.put("error", "Validation failed");
            response.put("path", request.getRequestURI());
            response.put("violations", violations);

            return ResponseEntity.badRequest().body(response);
        }

        // 🔵 409 - Duplicate Payment
        @ExceptionHandler(DuplicatePaymentException.class)
        public ResponseEntity<Map<String, Object>> handleDuplicate(
                DuplicatePaymentException ex,
                HttpServletRequest request) {

            Map<String, Object> response = new HashMap<>();
            response.put("timestamp", Instant.now());
            response.put("status", 409);
            response.put("error", ex.getMessage());
            response.put("path", request.getRequestURI());
            response.put("violations", Collections.emptyList());

            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex, HttpServletRequest request) {

            Map<String, Object> error = new HashMap<>();
            error.put("timestamp", Instant.now());
            error.put("status", 500);
            error.put("error", "Internal Server Error");
            error.put("message", ex.getMessage());  // ✅ ADD THIS
            error.put("path", request.getRequestURI());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
