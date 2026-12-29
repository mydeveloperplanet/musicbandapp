package com.mydeveloperplanet.musicbandapp.domain;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record Song(UUID id, String artist, String title, int lengthSeconds, List<Label> labels) {

    public Song {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(artist, "artist");
        Objects.requireNonNull(title, "title");
        labels = List.copyOf(labels);
    }
}
