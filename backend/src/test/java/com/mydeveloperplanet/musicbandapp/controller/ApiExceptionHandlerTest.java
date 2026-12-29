package com.mydeveloperplanet.musicbandapp.controller;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.ServletWebRequest;

class ApiExceptionHandlerTest {

    private final ApiExceptionHandler handler = new ApiExceptionHandler();

    @Test
    void shouldConvertPropertyNamesToSnakeCase() {
        assertThat(ApiExceptionHandler.toSnakeCase("lengthSeconds")).isEqualTo("length_seconds");
        assertThat(ApiExceptionHandler.toSnakeCase("labelIds")).isEqualTo("label_ids");
        assertThat(ApiExceptionHandler.toSnakeCase("artist")).isEqualTo("artist");
    }

    @Test
    void shouldListFieldErrorsWithMessages() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "songRequest");
        bindingResult.addError(new FieldError("songRequest", "lengthSeconds", "must be at most 3599"));
        bindingResult.addError(new FieldError("songRequest", "artist", null));
        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(methodParameter(), bindingResult);

        ResponseEntity<Object> response = handler.handleMethodArgumentNotValid(exception, HttpHeaders.EMPTY,
                HttpStatus.BAD_REQUEST, new ServletWebRequest(new MockHttpServletRequest()));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        ProblemDetail problem = (ProblemDetail) response.getBody();
        assertThat(problem).isNotNull();
        assertThat(problem.getProperties()).containsEntry(ApiExceptionHandler.ERRORS_PROPERTY, List.of(
                Map.of("field", "length_seconds", "message", "must be at most 3599"),
                Map.of("field", "artist", "message", "is invalid")));
    }

    private static MethodParameter methodParameter() {
        try {
            return new MethodParameter(ApiExceptionHandlerTest.class.getDeclaredMethod("methodParameter"), -1);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e);
        }
    }
}
