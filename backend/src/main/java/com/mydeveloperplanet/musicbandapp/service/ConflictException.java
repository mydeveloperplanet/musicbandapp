package com.mydeveloperplanet.musicbandapp.service;

/**
 * Thrown when a request conflicts with the current state, e.g. a duplicate name.
 */
public class ConflictException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ConflictException(String message) {
        super(message);
    }
}
