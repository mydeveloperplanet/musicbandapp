package com.mydeveloperplanet.musicbandapp.service;

/**
 * Thrown when a requested resource does not exist.
 */
public class NotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NotFoundException(String message) {
        super(message);
    }
}
