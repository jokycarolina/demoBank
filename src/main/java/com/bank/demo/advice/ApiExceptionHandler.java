package com.bank.demo.advice;

import com.bank.demo.exceptions.ApiError;
import com.bank.demo.exceptions.BankNotFoundException;
import com.bank.demo.exceptions.DuplicateBankException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.bank.demo.exceptions.ApiError.of;
import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class ApiExceptionHandler {

    // 404 - Not Found
    @ExceptionHandler(BankNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(BankNotFoundException ex) {
        return ResponseEntity.status(NOT_FOUND)
                .body(of("NOT_FOUND", ex.getMessage()));
    }

    // 409 - Duplicate
    @ExceptionHandler(DuplicateBankException.class)
    public ResponseEntity<ApiError> handleDuplicate(DuplicateBankException ex) {
        return ResponseEntity.status(CONFLICT)
                .body(of("DUPLICATE", ex.getMessage()));
    }

    // 400 - Validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        return ResponseEntity.status(BAD_REQUEST)
                .body(of("VALIDATION_ERROR", "Invalid or incomplete data"));
    }

    // 500 - Unhandled
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
        return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                .body(of("INTERNAL_ERROR", ex.getMessage()));
    }
}
