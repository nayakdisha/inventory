package com.example.supplier.Exception;

import com.example.supplier.Dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Validation Errors (Form validation)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldError().getDefaultMessage();
        return new ResponseEntity<>(new ApiResponse(msg, false), HttpStatus.BAD_REQUEST);
    }

    // 2. Custom Business Errors (Duplicate name, Not found, etc.)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse> handleBusinessErrors(RuntimeException ex) {
        return new ResponseEntity<>(new ApiResponse(ex.getMessage(), false), HttpStatus.BAD_REQUEST);
    }
}