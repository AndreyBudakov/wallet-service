package com.itc.wallet.adapter.rest.exception;

import com.itc.wallet.domain.exception.InsufficientFundsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.NoSuchElementException;

@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler({ NoSuchElementException.class })
    ResponseEntity<ApiError> notFound(RuntimeException ex)
    { return resp(404, "WALLET_NOT_FOUND", ex.getMessage()); }

    @ExceptionHandler({ IllegalArgumentException.class })
    ResponseEntity<ApiError> badRequest(RuntimeException ex)
    { return resp(400, "BAD_REQUEST", ex.getMessage()); }

    @ExceptionHandler({ InsufficientFundsException.class })
    ResponseEntity<ApiError> conflict(RuntimeException ex)
    { return resp(409, "INSUFFICIENT_FUNDS", ex.getMessage()); }

    @ExceptionHandler({ MethodArgumentNotValidException.class })
    ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex)
    { return resp(400, "VALIDATION", "Request invalid"); }

    private ResponseEntity<ApiError> resp(int status, String code, String msg) {
        return ResponseEntity.status(status).body(new ApiError(code, msg, Instant.now()));
    }
    record ApiError(String code, String message, Instant timestamp) {}
}

