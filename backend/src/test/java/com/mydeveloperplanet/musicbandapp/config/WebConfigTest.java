package com.mydeveloperplanet.musicbandapp.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;

class WebConfigTest {

    @Test
    void shouldPrefixControllersWithApi() {
        ExposedPathMatchConfigurer configurer = new ExposedPathMatchConfigurer();

        new WebConfig(new CorsProperties(List.of())).configurePathMatch(configurer);

        assertThat(configurer.prefixes()).hasSize(1).hasEntrySatisfying("/api", predicate -> {
            assertThat(predicate.test(controllerType())).isTrue();
            assertThat(predicate.test(String.class)).isFalse();
        });
    }

    @Test
    void shouldNotAllowCrossOriginCallsByDefault() {
        ExposedCorsRegistry registry = new ExposedCorsRegistry();

        new WebConfig(new CorsProperties(List.of())).addCorsMappings(registry);

        assertThat(registry.configurations()).isEmpty();
    }

    @Test
    void shouldAllowConfiguredOriginsOnApi() {
        ExposedCorsRegistry registry = new ExposedCorsRegistry();

        new WebConfig(new CorsProperties(List.of("http://localhost:5173"))).addCorsMappings(registry);

        assertThat(registry.configurations()).containsOnlyKeys("/api/**");
        CorsConfiguration configuration = registry.configurations().get("/api/**");
        assertThat(configuration.getAllowedOrigins()).containsExactly("http://localhost:5173");
        assertThat(configuration.getAllowedMethods()).containsExactly("GET", "POST", "PUT", "DELETE");
        assertThat(configuration.getAllowCredentials()).isNull();
    }

    private static Class<?> controllerType() {
        try {
            return Class.forName("com.mydeveloperplanet.musicbandapp.controller.SongController");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    private static final class ExposedPathMatchConfigurer extends PathMatchConfigurer {

        Map<String, Predicate<Class<?>>> prefixes() {
            return getPathPrefixes();
        }
    }

    private static final class ExposedCorsRegistry extends CorsRegistry {

        Map<String, CorsConfiguration> configurations() {
            return getCorsConfigurations();
        }
    }
}
