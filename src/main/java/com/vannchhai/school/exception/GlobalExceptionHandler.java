package com.vannchhai.school.exception;

import org.springframework.boot.micrometer.observation.autoconfigure.ObservationProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.vannchhai.school.dto.dtoErrors.ApiErrorResponse;
import com.vannchhai.school.dto.dtoErrors.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFound(
        ResourceNotFoundException ex,
        HttpServletRequest request
    ) {
        ApiErrorResponse response = new ApiErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            "RESOURCE_NOT_FOUND",
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(response);
    }

    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBadRequest(BadRequestException ex,
                                            HttpServletRequest request) {
        log.warn("Bad Request: {}", ex.getMessage());

        return ErrorResponse.of(HttpStatus.BAD_REQUEST, 
            ex.getMessage(), 
            request.getRequestURI());
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleConflict(ConflictException ex, HttpServletRequest request) {
        return ErrorResponse.of(HttpStatus.CONFLICT,
                                ex.getMessage(),
                                request.getRequestURI());
    }

    public ErrorResponse handleGeneric(Exception ex, HttpServletRequest request){
        log.error("Unexpected error", ex);
        return ErrorResponse.of(HttpStatus.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred",
            request.getRequestURI()); 
    }
}
