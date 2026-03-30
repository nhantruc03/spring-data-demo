package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception for Edge Case: Unique Constraint Violations 
 */
@ResponseStatus(HttpStatus.CONFLICT) // Resolves map HTTP 409
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
