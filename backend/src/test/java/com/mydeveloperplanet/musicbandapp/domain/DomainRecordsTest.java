package com.mydeveloperplanet.musicbandapp.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class DomainRecordsTest {

    private static final UUID ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    @Test
    void labelShouldRequireIdAndName() {
        assertThatNullPointerException().isThrownBy(() -> new Label(null, "funk")).withMessage("id");
        assertThatNullPointerException().isThrownBy(() -> new Label(ID, null)).withMessage("name");
    }

    @Test
    void songShouldRequireIdArtistAndTitle() {
        assertThatNullPointerException().isThrownBy(() -> new Song(null, "Chic", "Le Freak", 328, List.of()))
                .withMessage("id");
        assertThatNullPointerException().isThrownBy(() -> new Song(ID, null, "Le Freak", 328, List.of()))
                .withMessage("artist");
        assertThatNullPointerException().isThrownBy(() -> new Song(ID, "Chic", null, 328, List.of()))
                .withMessage("title");
    }

    @Test
    void songShouldCopyLabels() {
        List<Label> labels = new ArrayList<>(List.of(new Label(ID, "funk")));
        Song song = new Song(ID, "Chic", "Le Freak", 328, labels);

        labels.clear();

        assertThat(song.labels()).containsExactly(new Label(ID, "funk"));
    }

    @Test
    void songDataShouldRequireArtistAndTitle() {
        assertThatNullPointerException().isThrownBy(() -> new SongData(null, "Le Freak", 328, Set.of()))
                .withMessage("artist");
        assertThatNullPointerException().isThrownBy(() -> new SongData("Chic", null, 328, Set.of()))
                .withMessage("title");
    }

    @Test
    void songDataShouldTreatMissingLabelsAsEmpty() {
        assertThat(new SongData("Chic", "Le Freak", 328, null).labelIds()).isEmpty();
        assertThat(new SongData("Chic", "Le Freak", 328, Set.of(ID)).labelIds()).containsExactly(ID);
    }
}
