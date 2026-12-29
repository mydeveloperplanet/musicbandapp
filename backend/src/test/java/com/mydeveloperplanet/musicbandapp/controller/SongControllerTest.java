package com.mydeveloperplanet.musicbandapp.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.config.CorsProperties;
import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;
import com.mydeveloperplanet.musicbandapp.service.ConflictException;
import com.mydeveloperplanet.musicbandapp.service.InvalidInputException;
import com.mydeveloperplanet.musicbandapp.service.NotFoundException;
import com.mydeveloperplanet.musicbandapp.service.SongService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(SongController.class)
@EnableConfigurationProperties(CorsProperties.class)
class SongControllerTest {

    private static final UUID SONG_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID LABEL_ID = UUID.fromString("00000000-0000-0000-0000-000000000002");
    private static final Song SONG = new Song(SONG_ID, "Chic", "Le Freak", 328, List.of(new Label(LABEL_ID, "disco")));
    private static final String VALID_REQUEST = """
            {"artist": "Chic", "title": "Le Freak", "length_seconds": 328, "label_ids": ["%s"]}
            """.formatted(LABEL_ID);

    private final MockMvcTester mvc;

    @MockitoBean
    private SongService songService;

    @Autowired
    SongControllerTest(MockMvcTester mvc) {
        this.mvc = mvc;
    }

    @Test
    void shouldListSongs() {
        when(songService.findAll()).thenReturn(List.of(SONG));

        assertThat(mvc.get().uri("/api/songs"))
                .hasStatusOk()
                .hasContentType(MediaType.APPLICATION_JSON)
                .bodyJson()
                .isStrictlyEqualTo("""
                        {"items": [{"id": "%s", "artist": "Chic", "title": "Le Freak", "length_seconds": 328,
                                    "labels": [{"id": "%s", "name": "disco"}]}]}
                        """.formatted(SONG_ID, LABEL_ID));
    }

    @Test
    void shouldGetSong() {
        when(songService.findById(SONG_ID)).thenReturn(SONG);

        assertThat(mvc.get().uri("/api/songs/{id}", SONG_ID))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.title").isEqualTo("Le Freak");
    }

    @Test
    void shouldReturn404ForUnknownSong() {
        when(songService.findById(SONG_ID)).thenThrow(new NotFoundException("Song " + SONG_ID + " does not exist"));

        assertThat(mvc.get().uri("/api/songs/{id}", SONG_ID))
                .hasStatus(404)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 404, "title": "Not Found", "detail": "Song %s does not exist"}
                        """.formatted(SONG_ID));
    }

    @Test
    void shouldReturn400ForMalformedId() {
        assertThat(mvc.get().uri("/api/songs/not-a-uuid"))
                .hasStatus(400)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
        verifyNoInteractions(songService);
    }

    @Test
    void shouldCreateSong() {
        when(songService.create(new SongData("Chic", "Le Freak", 328, Set.of(LABEL_ID)))).thenReturn(SONG);

        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON).content(VALID_REQUEST))
                .hasStatus(201)
                .hasHeader("Location", "http://localhost/api/songs/" + SONG_ID)
                .bodyJson()
                .extractingPath("$.id").isEqualTo(SONG_ID.toString());
    }

    @Test
    void shouldReturn400WithFieldErrorsForInvalidSong() {
        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"artist": "   ", "title": "Le Freak", "length_seconds": 3600}
                        """))
                .hasStatus(400)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 400, "detail": "The request is invalid"}
                        """)
                .extractingPath("$.errors[*].field").asArray()
                .containsExactlyInAnyOrder("artist", "length_seconds");
        verifyNoInteractions(songService);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 3600})
    void shouldRejectLengthOutOfRange(int length) {
        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"artist": "Chic", "title": "Le Freak", "length_seconds": %d}
                        """.formatted(length)))
                .hasStatus(400);
        verifyNoInteractions(songService);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3599})
    void shouldAcceptLengthBoundaries(int length) {
        when(songService.create(any())).thenReturn(SONG);

        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"artist": "Chic", "title": "Le Freak", "length_seconds": %d}
                        """.formatted(length)))
                .hasStatus(201);
        verify(songService).create(new SongData("Chic", "Le Freak", length, Set.of()));
    }

    @Test
    void shouldReturn400ForUnknownProperty() {
        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"artist": "Chic", "title": "Le Freak", "length_seconds": 328, "genre": "disco"}
                        """))
                .hasStatus(400)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 400, "errors": [{"field": "genre", "message": "is not a known property"}]}
                        """);
        verifyNoInteractions(songService);
    }

    @Test
    void shouldReturn400ForMalformedJson() {
        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON).content("{"))
                .hasStatus(400)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 400, "detail": "The request body is not readable or contains invalid values", "errors": []}
                        """);
    }

    @Test
    void shouldReturn415ForUnsupportedContentType() {
        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.TEXT_PLAIN).content(VALID_REQUEST))
                .hasStatus(415);
    }

    @Test
    void shouldReturn405ForUnsupportedMethod() {
        assertThat(mvc.patch().uri("/api/songs")).hasStatus(405);
    }

    @Test
    void shouldReturn400ForUnknownLabel() {
        when(songService.create(any()))
                .thenThrow(new InvalidInputException("label_ids", "contains a label that does not exist"));

        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON).content(VALID_REQUEST))
                .hasStatus(400)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"errors": [{"field": "label_ids", "message": "contains a label that does not exist"}]}
                        """);
    }

    @Test
    void shouldReturn409ForDuplicateSong() {
        when(songService.create(any())).thenThrow(new ConflictException("duplicate"));

        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON).content(VALID_REQUEST))
                .hasStatus(409)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 409, "detail": "duplicate"}
                        """);
    }

    @Test
    void shouldReturn409ForConcurrentDuplicate() {
        when(songService.create(any())).thenThrow(new DuplicateKeyException("ux_song_artist_title violated"));

        assertThat(mvc.post().uri("/api/songs").contentType(MediaType.APPLICATION_JSON).content(VALID_REQUEST))
                .hasStatus(409)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 409, "detail": "The request conflicts with the current state of the data"}
                        """);
    }

    @Test
    void shouldReturn500WithoutInternalDetails() {
        when(songService.findAll()).thenThrow(new IllegalStateException("secret internals"));

        assertThat(mvc.get().uri("/api/songs"))
                .hasStatus(500)
                .hasContentType(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .isLenientlyEqualTo("""
                        {"status": 500, "detail": "An unexpected error occurred"}
                        """);
    }

    @Test
    void shouldUpdateSong() {
        when(songService.update(SONG_ID, new SongData("Chic", "Le Freak", 328, Set.of(LABEL_ID)))).thenReturn(SONG);

        assertThat(mvc.put().uri("/api/songs/{id}", SONG_ID).contentType(MediaType.APPLICATION_JSON)
                .content(VALID_REQUEST))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$.labels[0].name").isEqualTo("disco");
    }

    @Test
    void shouldDeleteSong() {
        assertThat(mvc.delete().uri("/api/songs/{id}", SONG_ID)).hasStatus(204);
        verify(songService).delete(SONG_ID);
    }

    @Test
    void shouldReturn404WhenDeletingUnknownSong() {
        doThrow(new NotFoundException("missing")).when(songService).delete(SONG_ID);

        assertThat(mvc.delete().uri("/api/songs/{id}", SONG_ID)).hasStatus(404);
    }
}
