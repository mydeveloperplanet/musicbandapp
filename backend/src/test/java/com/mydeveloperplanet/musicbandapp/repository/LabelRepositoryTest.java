package com.mydeveloperplanet.musicbandapp.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.TestcontainersConfiguration;
import com.mydeveloperplanet.musicbandapp.domain.Label;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.simple.JdbcClient;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({TestcontainersConfiguration.class, LabelRepository.class})
class LabelRepositoryTest {

    private final LabelRepository repository;
    private final JdbcClient jdbcClient;

    @Autowired
    LabelRepositoryTest(LabelRepository repository, JdbcClient jdbcClient) {
        this.repository = repository;
        this.jdbcClient = jdbcClient;
    }

    @Test
    void shouldInsertAndFindLabel() {
        Label inserted = repository.insert("funk");

        assertThat(inserted.id()).isNotNull();
        assertThat(inserted.name()).isEqualTo("funk");
        assertThat(repository.findById(inserted.id())).contains(inserted);
    }

    @Test
    void shouldReturnEmptyWhenLabelDoesNotExist() {
        assertThat(repository.findById(UUID.randomUUID())).isEmpty();
    }

    @Test
    void shouldListLabelsAlphabeticallyIgnoringCase() {
        repository.insert("rock");
        repository.insert("Disco");
        repository.insert("ballad");

        assertThat(repository.findAll()).extracting(Label::name).containsExactly("ballad", "Disco", "rock");
    }

    @Test
    void shouldDetectExistingNameIgnoringCase() {
        repository.insert("Funk");

        assertThat(repository.existsByName("fUNK")).isTrue();
        assertThat(repository.existsByName("soul")).isFalse();
    }

    @Test
    void shouldDetectExistingNameOfOtherLabelOnly() {
        Label funk = repository.insert("funk");
        Label soul = repository.insert("soul");

        assertThat(repository.existsByNameExcludingId("FUNK", funk.id())).isFalse();
        assertThat(repository.existsByNameExcludingId("FUNK", soul.id())).isTrue();
    }

    @Test
    void shouldRejectDuplicateNameIgnoringCaseInDatabase() {
        repository.insert("funk");

        assertThatThrownBy(() -> repository.insert("FUNK")).isInstanceOf(DuplicateKeyException.class);
    }

    @Test
    void shouldRejectBlankNameInDatabase() {
        assertThatThrownBy(() -> repository.insert("  ")).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void shouldCountExistingIds() {
        Label funk = repository.insert("funk");
        Label soul = repository.insert("soul");

        assertThat(repository.countByIds(Set.of(funk.id(), soul.id(), UUID.randomUUID()))).isEqualTo(2);
        assertThat(repository.countByIds(List.of())).isZero();
    }

    @Test
    void shouldUpdateName() {
        Label funk = repository.insert("funk");

        assertThat(repository.update(funk.id(), "disco")).contains(new Label(funk.id(), "disco"));
        assertThat(repository.findById(funk.id())).contains(new Label(funk.id(), "disco"));
    }

    @Test
    void shouldReturnEmptyWhenUpdatingUnknownLabel() {
        assertThat(repository.update(UUID.randomUUID(), "disco")).isEmpty();
    }

    @Test
    void shouldDeleteLabel() {
        Label funk = repository.insert("funk");

        assertThat(repository.deleteById(funk.id())).isTrue();
        assertThat(repository.findById(funk.id())).isEmpty();
        assertThat(repository.deleteById(funk.id())).isFalse();
    }

    @Test
    void shouldReportWhetherLabelIsInUse() {
        Label used = repository.insert("used");
        Label unused = repository.insert("unused");
        UUID songId = jdbcClient.sql("INSERT INTO song (artist, title, length_seconds) VALUES ('Chic', 'Le Freak', 328) RETURNING id")
                .query(UUID.class).single();
        jdbcClient.sql("INSERT INTO song_label (song_id, label_id) VALUES (:songId, :labelId)")
                .param("songId", songId).param("labelId", used.id()).update();

        assertThat(repository.isInUse(used.id())).isTrue();
        assertThat(repository.isInUse(unused.id())).isFalse();
        assertThatThrownBy(() -> repository.deleteById(used.id()))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
