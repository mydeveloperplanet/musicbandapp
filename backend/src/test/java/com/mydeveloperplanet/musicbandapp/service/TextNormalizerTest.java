package com.mydeveloperplanet.musicbandapp.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class TextNormalizerTest {

    @Test
    void shouldStripSurroundingWhitespace() {
        assertThat(TextNormalizer.normalize("artist", " \t Earth, Wind & Fire \n")).isEqualTo("Earth, Wind & Fire");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   ", "\u2003"})
    void shouldRejectBlankText(String value) {
        assertThatThrownBy(() -> TextNormalizer.normalize("title", value))
                .isInstanceOfSatisfying(InvalidInputException.class, ex -> {
                    assertThat(ex.getField()).isEqualTo("title");
                    assertThat(ex.getMessage()).isEqualTo("must not be blank");
                });
    }
}
