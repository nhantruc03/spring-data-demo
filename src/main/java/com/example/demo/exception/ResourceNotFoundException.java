package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception for Edge Case: Requesting something that doesn't exist
 */
@ResponseStatus(HttpStatus.NOT_FOUND) // Will automatically resolve to map HTTP 404
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
