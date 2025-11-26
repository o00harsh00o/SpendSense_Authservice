package com.spendsense.authservice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        // simple handler - you can extend
        ex.printStackTrace();
        return ResponseEntity.status(500).body("Internal server error: " + ex.getMessage());
    }
}
