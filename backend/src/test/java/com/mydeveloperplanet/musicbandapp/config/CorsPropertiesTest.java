package com.mydeveloperplanet.musicbandapp.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class CorsPropertiesTest {

    @Test
    void shouldDefaultToNoOrigins() {
        assertThat(new CorsProperties(null).allowedOrigins()).isEmpty();
    }

    @Test
    void shouldCopyOrigins() {
        List<String> origins = new ArrayList<>(List.of("http://localhost:5173"));
        CorsProperties properties = new CorsProperties(origins);

        origins.clear();

        assertThat(properties.allowedOrigins()).containsExactly("http://localhost:5173");
    }
}
