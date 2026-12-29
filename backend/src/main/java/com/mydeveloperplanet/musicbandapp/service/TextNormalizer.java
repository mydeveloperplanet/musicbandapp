package com.mydeveloperplanet.musicbandapp.service;

/**
 * Removes surrounding spaces from text input and rejects text that is blank afterwards.
 */
final class TextNormalizer {

    private TextNormalizer() {
    }

    static String normalize(String field, String value) {
        String stripped = value == null ? "" : value.strip();
        if (stripped.isEmpty()) {
            throw new InvalidInputException(field, "must not be blank");
        }
        return stripped;
    }
}
