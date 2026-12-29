package com.mydeveloperplanet.musicbandapp.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.TestcontainersConfiguration;
import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({TestcontainersConfiguration.class, SongRepository.class, LabelRepository.class})
class SongRepositoryTest {

    private final SongRepository repository;
    private final LabelRepository labelRepository;

    @Autowired
    SongRepositoryTest(SongRepository repository, LabelRepository labelRepository) {
        this.repository = repository;
        this.labelRepository = labelRepository;
    }

    @Test
    void shouldInsertSongWithLabelsSortedAlphabetically() {
        Label soul = labelRepository.insert("soul");
        Label disco = labelRepository.insert("Disco");

        UUID id = repository.insert(new SongData("Chic", "Le Freak", 328, Set.of(soul.id(), disco.id())));

        assertThat(repository.findById(id)).contains(new Song(id, "Chic", "Le Freak", 328, List.of(disco, soul)));
    }

    @Test
    void shouldReturnEmptyWhenSongDoesNotExist() {
        assertThat(repository.findById(UUID.randomUUID())).isEmpty();
    }

    @Test
    void shouldListSongsByTitleThenArtistIgnoringCase() {
        Label funk = labelRepository.insert("funk");
        UUID b = repository.insert(new SongData("Prince", "kiss", 226, Set.of(funk.id())));
        UUID a = repository.insert(new SongData("Tom Jones", "Kiss", 210, Set.of()));
        UUID c = repository.insert(new SongData("Chic", "Good Times", 488, Set.of()));

        assertThat(repository.findAll())
                .extracting(Song::id, Song::labels)
                .containsExactly(
                        tuple(c, List.of()),
                        tuple(b, List.of(funk)),
                        tuple(a, List.of()));
    }

    @Test
    void shouldDetectDuplicateArtistAndTitleIgnoringCase() {
        UUID id = repository.insert(new SongData("Chic", "Le Freak", 328, Set.of()));

        assertThat(repository.existsByArtistAndTitle("CHIC", "le freak")).isTrue();
        assertThat(repository.existsByArtistAndTitle("Chic", "Good Times")).isFalse();
        assertThat(repository.existsByArtistAndTitle("Prince", "Le Freak")).isFalse();
        assertThat(repository.existsByArtistAndTitleExcludingId("CHIC", "le freak", id)).isFalse();
        assertThat(repository.existsByArtistAndTitleExcludingId("CHIC", "le freak", UUID.randomUUID())).isTrue();
    }

    @Test
    void shouldRejectDuplicateArtistAndTitleInDatabase() {
        repository.insert(new SongData("Chic", "Le Freak", 328, Set.of()));

        assertThatThrownBy(() -> repository.insert(new SongData("CHIC", "LE FREAK", 300, Set.of())))
                .isInstanceOf(DuplicateKeyException.class);
    }

    @Test
    void shouldRejectInvalidLengthInDatabase() {
        assertThatThrownBy(() -> repository.insert(new SongData("Chic", "Le Freak", 3600, Set.of())))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void shouldReplaceSongDataAndLabels() {
        Label funk = labelRepository.insert("funk");
        Label disco = labelRepository.insert("disco");
        UUID id = repository.insert(new SongData("Chic", "Le Freak", 328, Set.of(funk.id())));

        boolean updated = repository.update(id, new SongData("Chic", "Good Times", 488, Set.of(disco.id())));

        assertThat(updated).isTrue();
        assertThat(repository.findById(id)).contains(new Song(id, "Chic", "Good Times", 488, List.of(disco)));
    }

    @Test
    void shouldNotUpdateUnknownSong() {
        assertThat(repository.update(UUID.randomUUID(), new SongData("Chic", "Le Freak", 328, Set.of()))).isFalse();
    }

    @Test
    void shouldDeleteSongButKeepLabels() {
        Label funk = labelRepository.insert("funk");
        UUID id = repository.insert(new SongData("Chic", "Le Freak", 328, Set.of(funk.id())));

        assertThat(repository.deleteById(id)).isTrue();
        assertThat(repository.findById(id)).isEmpty();
        assertThat(labelRepository.findById(funk.id())).contains(funk);
        assertThat(labelRepository.isInUse(funk.id())).isFalse();
        assertThat(repository.deleteById(id)).isFalse();
    }
}
