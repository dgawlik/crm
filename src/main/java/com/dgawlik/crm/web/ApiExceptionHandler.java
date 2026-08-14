package com.dgawlik.crm.web;

import java.time.Instant;

import com.dgawlik.crm.common.CrmException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(CrmException.class)
    ResponseEntity<ApiError> handleCrmException(CrmException exception) {
        return ResponseEntity.status(exception.status())
                .body(new ApiError(Instant.now(), exception.status().value(), exception.code().name(), exception.getMessage()));
    }

    @ExceptionHandler({ MethodArgumentTypeMismatchException.class, HttpMessageNotReadableException.class })
    ResponseEntity<ApiError> handleMalformedInput(Exception exception) {
        return ResponseEntity.badRequest()
                .body(new ApiError(Instant.now(), HttpStatus.BAD_REQUEST.value(), "VALIDATION_ERROR", "Request is malformed."));
    }

    public record ApiError(Instant timestamp, int status, String code, String message) {
    }
}

