package com.interviewprep.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import org.springframework.web.bind.MethodArgumentNotValidException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, Object>> handleValidationException(
        MethodArgumentNotValidException ex
) {

    String errorMessage =
            ex.getBindingResult()
                    .getFieldError()
                    .getDefaultMessage();

    return ResponseEntity
            .badRequest()
            .body(
                    Map.of(
                            "message", errorMessage,
                            "status", 400
                    )
            );
}
}