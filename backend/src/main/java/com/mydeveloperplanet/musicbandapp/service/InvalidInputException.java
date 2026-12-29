package com.mydeveloperplanet.musicbandapp.service;

/**
 * Thrown when a request property is invalid according to a business rule.
 */
public class InvalidInputException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String field;

    public InvalidInputException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
