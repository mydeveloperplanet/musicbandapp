package com.mydeveloperplanet.musicbandapp.config;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Origins that may call the REST API from another origin, e.g. the frontend development server.
 * Empty by default: in production the frontend is served from the same origin as the API (SDD.DD_003).
 */
@ConfigurationProperties("musicbandapp.cors")
public record CorsProperties(List<String> allowedOrigins) {

    public CorsProperties {
        allowedOrigins = allowedOrigins == null ? List.of() : List.copyOf(allowedOrigins);
    }
}
