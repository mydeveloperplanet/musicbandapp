package com.mydeveloperplanet.musicbandapp;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;

import com.jayway.jsonpath.JsonPath;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

/**
 * Verifies the HTTP contract of api/openapi.yaml against a real PostgreSQL database.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ApiContractTest {

    private final MockMvcTester mvc;
    private final JdbcClient jdbcClient;

    @Autowired
    ApiContractTest(MockMvcTester mvc, JdbcClient jdbcClient) {
        this.mvc = mvc;
        this.jdbcClient = jdbcClient;
    }

    @BeforeEach
    void cleanDatabase() {
        jdbcClient.sql("TRUNCATE song_label, song, label CASCADE").update();
    }

    @Test
    void shouldReturnEmptyRepertoire() {
        assertThat(mvc.get().uri("/api/songs")).hasStatusOk().bodyJson().isStrictlyEqualTo("""
                {"items": []}
                """);
    }

    @Test
    void shouldAddEditListAndDeleteSongsWithLabels() {
        String disco = createLabel("  Disco ");
        String funk = createLabel("funk");

        MvcTestResult created = post("/api/songs", """
                {"artist": " Chic ", "title": "Le Freak", "length_seconds": 328, "label_ids": ["%s", "%s"]}
                """.formatted(funk, disco));
        assertThat(created).hasStatus(201).bodyJson().isLenientlyEqualTo("""
                {"artist": "Chic", "title": "Le Freak", "length_seconds": 328,
                 "labels": [{"id": "%s", "name": "Disco"}, {"id": "%s", "name": "funk"}]}
                """.formatted(disco, funk));
        String songId = id(created);
        assertThat(created.getResponse().getHeader("Location")).endsWith("/api/songs/" + songId);

        assertThat(post("/api/songs", """
                {"artist": "Prince", "title": "kiss", "length_seconds": 226}
                """)).hasStatus(201);

        assertThat(mvc.get().uri("/api/songs")).hasStatusOk().bodyJson()
                .extractingPath("$.items[*].title").asArray().containsExactly("kiss", "Le Freak");

        assertThat(mvc.put().uri("/api/songs/{id}", songId).contentType(MediaType.APPLICATION_JSON).content("""
                {"artist": "Chic", "title": "Good Times", "length_seconds": 488, "label_ids": ["%s"]}
                """.formatted(funk)))
                .hasStatusOk().bodyJson().isLenientlyEqualTo("""
                        {"id": "%s", "title": "Good Times", "length_seconds": 488, "labels": [{"name": "funk"}]}
                        """.formatted(songId));

        assertThat(mvc.get().uri("/api/songs/{id}", songId)).hasStatusOk().bodyJson()
                .extractingPath("$.labels[*].name").asArray().containsExactly("funk");

        assertThat(mvc.delete().uri("/api/songs/{id}", songId)).hasStatus(204);
        assertThat(mvc.get().uri("/api/songs/{id}", songId)).hasStatus(404)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
        assertThat(mvc.get().uri("/api/labels")).hasStatusOk().bodyJson()
                .extractingPath("$.items[*].name").asArray().containsExactly("Disco", "funk");
    }

    @Test
    void shouldRejectDuplicateSongIgnoringCaseAndSpaces() {
        post("/api/songs", """
                {"artist": "Chic", "title": "Le Freak", "length_seconds": 328}
                """);

        assertThat(post("/api/songs", """
                {"artist": " CHIC", "title": "le freak ", "length_seconds": 300}
                """)).hasStatus(409).hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
        assertThat(mvc.get().uri("/api/songs")).bodyJson().extractingPath("$.items").asArray().hasSize(1);
    }

    @Test
    void shouldRejectSongWithUnknownLabelAndStoreNothing() {
        assertThat(post("/api/songs", """
                {"artist": "Chic", "title": "Le Freak", "length_seconds": 328,
                 "label_ids": ["00000000-0000-0000-0000-000000000099"]}
                """)).hasStatus(400).bodyJson().isLenientlyEqualTo("""
                {"status": 400, "errors": [{"field": "label_ids"}]}
                """);
        assertThat(mvc.get().uri("/api/songs")).bodyJson().isStrictlyEqualTo("""
                {"items": []}
                """);
    }

    @Test
    void shouldRejectBlankTitle() {
        assertThat(post("/api/songs", """
                {"artist": "Chic", "title": "   ", "length_seconds": 328}
                """)).hasStatus(400).bodyJson().extractingPath("$.errors[0].field").isEqualTo("title");
    }

    @Test
    void shouldReturn404WhenEditingUnknownSong() {
        assertThat(mvc.put().uri("/api/songs/00000000-0000-0000-0000-000000000099")
                .contentType(MediaType.APPLICATION_JSON).content("""
                        {"artist": "Chic", "title": "Le Freak", "length_seconds": 328}
                        """)).hasStatus(404);
    }

    @Test
    void shouldManageLabels() {
        String funk = createLabel("funk");

        assertThat(post("/api/labels", """
                {"name": " FUNK "}
                """)).hasStatus(409);

        assertThat(mvc.put().uri("/api/labels/{id}", funk).contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "Funk"}
                """)).hasStatusOk().bodyJson().isStrictlyEqualTo("""
                {"id": "%s", "name": "Funk"}
                """.formatted(funk));

        String soul = createLabel("soul");
        assertThat(mvc.put().uri("/api/labels/{id}", soul).contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "funk"}
                """)).hasStatus(409);

        post("/api/songs", """
                {"artist": "Chic", "title": "Le Freak", "length_seconds": 328, "label_ids": ["%s"]}
                """.formatted(funk));
        assertThat(mvc.delete().uri("/api/labels/{id}", funk)).hasStatus(409)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
        assertThat(mvc.delete().uri("/api/labels/{id}", soul)).hasStatus(204);
        assertThat(mvc.delete().uri("/api/labels/{id}", soul)).hasStatus(404);
        assertThat(mvc.put().uri("/api/labels/{id}", soul).contentType(MediaType.APPLICATION_JSON).content("""
                {"name": "soul"}
                """)).hasStatus(404);

        assertThat(mvc.get().uri("/api/labels")).hasStatusOk().bodyJson().isStrictlyEqualTo("""
                {"items": [{"id": "%s", "name": "Funk"}]}
                """.formatted(funk));
    }

    private String createLabel(String name) {
        MvcTestResult result = post("/api/labels", """
                {"name": "%s"}
                """.formatted(name));
        assertThat(result).hasStatus(201);
        return id(result);
    }

    private MvcTestResult post(String uri, String body) {
        return mvc.post().uri(uri).contentType(MediaType.APPLICATION_JSON).content(body).exchange();
    }

    private static String id(MvcTestResult result) {
        return JsonPath.read(new String(result.getResponse().getContentAsByteArray(), StandardCharsets.UTF_8), "$.id");
    }
}
