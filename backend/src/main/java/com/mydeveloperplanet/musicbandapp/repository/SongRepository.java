package com.mydeveloperplanet.musicbandapp.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class SongRepository {

    private static final String SELECT_SONGS_WITH_LABELS = """
            SELECT s.id, s.artist, s.title, s.length_seconds, l.id AS label_id, l.name AS label_name
            FROM song s
            LEFT JOIN song_label sl ON sl.song_id = s.id
            LEFT JOIN label l ON l.id = sl.label_id
            """;

    private static final String ORDER_SONGS_WITH_LABELS = """
             ORDER BY lower(s.title), lower(s.artist), s.title, s.artist, s.id, lower(l.name), l.name
            """;

    private final JdbcClient jdbcClient;

    public SongRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Song> findAll() {
        return toSongs(jdbcClient.sql(SELECT_SONGS_WITH_LABELS + ORDER_SONGS_WITH_LABELS)
                .query(SongRepository::mapRow)
                .list());
    }

    public Optional<Song> findById(UUID id) {
        return toSongs(jdbcClient.sql(SELECT_SONGS_WITH_LABELS + "WHERE s.id = :id" + ORDER_SONGS_WITH_LABELS)
                .param("id", id)
                .query(SongRepository::mapRow)
                .list())
                .stream()
                .findFirst();
    }

    public boolean existsByArtistAndTitle(String artist, String title) {
        return jdbcClient.sql("""
                        SELECT EXISTS (SELECT 1 FROM song WHERE lower(artist) = lower(:artist) AND lower(title) = lower(:title))
                        """)
                .param("artist", artist)
                .param("title", title)
                .query(Boolean.class)
                .single();
    }

    public boolean existsByArtistAndTitleExcludingId(String artist, String title, UUID excludedId) {
        return jdbcClient.sql("""
                        SELECT EXISTS (SELECT 1 FROM song
                                       WHERE lower(artist) = lower(:artist) AND lower(title) = lower(:title)
                                         AND id <> :excludedId)
                        """)
                .param("artist", artist)
                .param("title", title)
                .param("excludedId", excludedId)
                .query(Boolean.class)
                .single();
    }

    public UUID insert(SongData data) {
        UUID id = jdbcClient.sql("""
                        INSERT INTO song (artist, title, length_seconds) VALUES (:artist, :title, :lengthSeconds)
                        RETURNING id
                        """)
                .param("artist", data.artist())
                .param("title", data.title())
                .param("lengthSeconds", data.lengthSeconds())
                .query(UUID.class)
                .single();
        insertLabels(id, data);
        return id;
    }

    public boolean update(UUID id, SongData data) {
        int updated = jdbcClient.sql("""
                        UPDATE song SET artist = :artist, title = :title, length_seconds = :lengthSeconds
                        WHERE id = :id
                        """)
                .param("id", id)
                .param("artist", data.artist())
                .param("title", data.title())
                .param("lengthSeconds", data.lengthSeconds())
                .update();
        if (updated == 0) {
            return false;
        }
        jdbcClient.sql("DELETE FROM song_label WHERE song_id = :id")
                .param("id", id)
                .update();
        insertLabels(id, data);
        return true;
    }

    public boolean deleteById(UUID id) {
        return jdbcClient.sql("DELETE FROM song WHERE id = :id")
                .param("id", id)
                .update() == 1;
    }

    private void insertLabels(UUID songId, SongData data) {
        for (UUID labelId : data.labelIds()) {
            jdbcClient.sql("INSERT INTO song_label (song_id, label_id) VALUES (:songId, :labelId)")
                    .param("songId", songId)
                    .param("labelId", labelId)
                    .update();
        }
    }

    private static SongRow mapRow(ResultSet rs, int rowNum) throws SQLException {
        UUID labelId = rs.getObject("label_id", UUID.class);
        return new SongRow(
                rs.getObject("id", UUID.class),
                rs.getString("artist"),
                rs.getString("title"),
                rs.getInt("length_seconds"),
                labelId == null ? null : new Label(labelId, rs.getString("label_name")));
    }

    private static List<Song> toSongs(List<SongRow> rows) {
        Map<UUID, List<SongRow>> rowsBySong = new LinkedHashMap<>();
        for (SongRow row : rows) {
            rowsBySong.computeIfAbsent(row.id(), id -> new ArrayList<>()).add(row);
        }
        return rowsBySong.values().stream()
                .map(SongRepository::toSong)
                .toList();
    }

    private static Song toSong(List<SongRow> songRows) {
        SongRow first = songRows.getFirst();
        List<Label> labels = songRows.stream()
                .map(SongRow::label)
                .filter(Objects::nonNull)
                .toList();
        return new Song(first.id(), first.artist(), first.title(), first.lengthSeconds(), labels);
    }

    private record SongRow(UUID id, String artist, String title, int lengthSeconds, Label label) {
    }
}
