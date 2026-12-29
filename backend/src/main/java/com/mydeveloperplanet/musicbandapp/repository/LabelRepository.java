package com.mydeveloperplanet.musicbandapp.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Label;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class LabelRepository {

    private final JdbcClient jdbcClient;

    public LabelRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Label> findAll() {
        return jdbcClient.sql("SELECT id, name FROM label ORDER BY lower(name), name, id")
                .query(Label.class)
                .list();
    }

    public Optional<Label> findById(UUID id) {
        return jdbcClient.sql("SELECT id, name FROM label WHERE id = :id")
                .param("id", id)
                .query(Label.class)
                .optional();
    }

    public boolean existsByName(String name) {
        return jdbcClient.sql("SELECT EXISTS (SELECT 1 FROM label WHERE lower(name) = lower(:name))")
                .param("name", name)
                .query(Boolean.class)
                .single();
    }

    public boolean existsByNameExcludingId(String name, UUID excludedId) {
        return jdbcClient.sql("""
                        SELECT EXISTS (SELECT 1 FROM label WHERE lower(name) = lower(:name) AND id <> :excludedId)
                        """)
                .param("name", name)
                .param("excludedId", excludedId)
                .query(Boolean.class)
                .single();
    }

    public long countByIds(Collection<UUID> ids) {
        if (ids.isEmpty()) {
            return 0;
        }
        return jdbcClient.sql("SELECT count(*) FROM label WHERE id IN (:ids)")
                .param("ids", ids)
                .query(Long.class)
                .single();
    }

    public boolean isInUse(UUID id) {
        return jdbcClient.sql("SELECT EXISTS (SELECT 1 FROM song_label WHERE label_id = :id)")
                .param("id", id)
                .query(Boolean.class)
                .single();
    }

    public Label insert(String name) {
        return jdbcClient.sql("INSERT INTO label (name) VALUES (:name) RETURNING id, name")
                .param("name", name)
                .query(Label.class)
                .single();
    }

    public Optional<Label> update(UUID id, String name) {
        return jdbcClient.sql("UPDATE label SET name = :name WHERE id = :id RETURNING id, name")
                .param("id", id)
                .param("name", name)
                .query(Label.class)
                .optional();
    }

    public boolean deleteById(UUID id) {
        return jdbcClient.sql("DELETE FROM label WHERE id = :id")
                .param("id", id)
                .update() == 1;
    }
}
