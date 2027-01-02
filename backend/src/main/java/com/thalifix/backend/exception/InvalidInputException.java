package com.thalifix.backend.exception;

// Thrown when user input cannot produce a sensible nutrition target.
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }
}
