package com.mydeveloperplanet.musicbandapp.domain;

import java.util.Objects;
import java.util.UUID;

public record Label(UUID id, String name) {

    public Label {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
    }
}
