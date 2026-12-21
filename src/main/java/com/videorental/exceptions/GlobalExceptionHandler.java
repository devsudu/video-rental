package com.videorental.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({UserNotFoundException.class, VideoNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleNotFound(Exception exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", exception.getMessage() != null ? exception.getMessage() : "Resource not found"));
    }

    @ExceptionHandler({RequiredParamException.class})
    public ResponseEntity<Map<String, String>> handleBadRequest(RequiredParamException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", exception.getMessage() != null ? exception.getMessage() : "Missing required parameter"));
    }

    @ExceptionHandler({UserAlreadyPresentException.class})
    public ResponseEntity<Map<String, String>> handleResourceAlreadyPresent(UserAlreadyPresentException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", exception.getMessage() != null ? exception.getMessage() : "Resource Already present"));
    }
}
