package com.mydeveloperplanet.musicbandapp.domain;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Data of a song to add or replace, with the identifiers of the labels to assign.
 */
public record SongData(String artist, String title, int lengthSeconds, Set<UUID> labelIds) {

    public SongData {
        Objects.requireNonNull(artist, "artist");
        Objects.requireNonNull(title, "title");
        labelIds = labelIds == null ? Set.of() : Set.copyOf(labelIds);
    }
}
