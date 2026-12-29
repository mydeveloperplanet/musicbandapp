package com.mydeveloperplanet.musicbandapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Serves the REST API under {@code /api}, matching the server URL of the OpenAPI specification,
 * and allows cross-origin calls only from the configured origins.
 */
@Configuration(proxyBeanMethods = false)
public class WebConfig implements WebMvcConfigurer {

    static final String API_PREFIX = "/api";

    private final CorsProperties corsProperties;

    public WebConfig(CorsProperties corsProperties) {
        this.corsProperties = corsProperties;
    }

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix(API_PREFIX,
                HandlerTypePredicate.forBasePackage("com.mydeveloperplanet.musicbandapp.controller"));
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        if (!corsProperties.allowedOrigins().isEmpty()) {
            registry.addMapping(API_PREFIX + "/**")
                    .allowedOrigins(corsProperties.allowedOrigins().toArray(String[]::new))
                    .allowedMethods("GET", "POST", "PUT", "DELETE");
        }
    }
}
