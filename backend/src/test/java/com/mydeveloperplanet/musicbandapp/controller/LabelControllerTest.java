package com.mydeveloperplanet.musicbandapp.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.config.CorsProperties;
import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.service.ConflictException;
import com.mydeveloperplanet.musicbandapp.service.LabelService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(LabelController.class)
@EnableConfigurationProperties(CorsProperties.class)
class LabelControllerTest {

    private static final UUID ID = UUID.fromString("00000000-0000-0000-0000-000000000002");

    private final MockMvcTester mvc;

    @MockitoBean
    private LabelService labelService;

    @Autowired
    LabelControllerTest(MockMvcTester mvc) {
        this.mvc = mvc;
    }

    @Test
    void shouldListLabels() {
        when(labelService.findAll()).thenReturn(List.of(new Label(ID, "disco")));

        assertThat(mvc.get().uri("/api/labels"))
                .hasStatusOk()
                .bodyJson()
                .isStrictlyEqualTo("""
                        {"items": [{"id": "%s", "name": "disco"}]}
                        """.formatted(ID));
    }

    @Test
    void shouldCreateLabel() {
        when(labelService.create("disco")).thenReturn(new Label(ID, "disco"));

        assertThat(mvc.post().uri("/api/labels").contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "disco"}
                """))
                .hasStatus(201)
                .hasHeader("Location", "http://localhost/api/labels/" + ID)
                .bodyJson()
                .isStrictlyEqualTo("""
                        {"id": "%s", "name": "disco"}
                        """.formatted(ID));
    }

    @Test
    void shouldRejectTooLongName() {
        assertThat(mvc.post().uri("/api/labels").contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "%s"}
                """.formatted("x".repeat(31))))
                .hasStatus(400)
                .bodyJson()
                .extractingPath("$.errors[0].field").isEqualTo("name");
        verifyNoInteractions(labelService);
    }

    @Test
    void shouldAcceptMaximumNameLength() {
        String name = "x".repeat(30);
        when(labelService.create(name)).thenReturn(new Label(ID, name));

        assertThat(mvc.post().uri("/api/labels").contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "%s"}
                """.formatted(name)))
                .hasStatus(201);
    }

    @Test
    void shouldRejectMissingName() {
        assertThat(mvc.post().uri("/api/labels").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .hasStatus(400)
                .bodyJson()
                .extractingPath("$.errors[0].field").isEqualTo("name");
    }

    @Test
    void shouldRenameLabel() {
        when(labelService.rename(ID, "funk")).thenReturn(new Label(ID, "funk"));

        assertThat(mvc.put().uri("/api/labels/{id}", ID).contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "funk"}
                """))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.name").isEqualTo("funk");
    }

    @Test
    void shouldDeleteLabel() {
        assertThat(mvc.delete().uri("/api/labels/{id}", ID)).hasStatus(204);
        verify(labelService).delete(ID);
    }

    @Test
    void shouldReturn409WhenDeletingLabelInUse() {
        doThrow(new ConflictException("in use")).when(labelService).delete(ID);

        assertThat(mvc.delete().uri("/api/labels/{id}", ID))
                .hasStatus(409)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
    }
}
