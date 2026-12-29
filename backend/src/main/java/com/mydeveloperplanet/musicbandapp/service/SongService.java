package com.mydeveloperplanet.musicbandapp.service;

import java.util.List;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;
import com.mydeveloperplanet.musicbandapp.repository.LabelRepository;
import com.mydeveloperplanet.musicbandapp.repository.SongRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SongService {

    static final String ARTIST_FIELD = "artist";
    static final String TITLE_FIELD = "title";
    static final String LABEL_IDS_FIELD = "label_ids";

    private final SongRepository songRepository;
    private final LabelRepository labelRepository;

    public SongService(SongRepository songRepository, LabelRepository labelRepository) {
        this.songRepository = songRepository;
        this.labelRepository = labelRepository;
    }

    @Transactional(readOnly = true)
    public List<Song> findAll() {
        return songRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Song findById(UUID id) {
        return songRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    @Transactional
    public Song create(SongData data) {
        SongData normalized = normalize(data);
        if (songRepository.existsByArtistAndTitle(normalized.artist(), normalized.title())) {
            throw duplicate(normalized);
        }
        UUID id = songRepository.insert(normalized);
        return songRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    @Transactional
    public Song update(UUID id, SongData data) {
        SongData normalized = normalize(data);
        if (songRepository.findById(id).isEmpty()) {
            throw notFound(id);
        }
        if (songRepository.existsByArtistAndTitleExcludingId(normalized.artist(), normalized.title(), id)) {
            throw duplicate(normalized);
        }
        if (!songRepository.update(id, normalized)) {
            throw notFound(id);
        }
        return songRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    @Transactional
    public void delete(UUID id) {
        if (!songRepository.deleteById(id)) {
            throw notFound(id);
        }
    }

    private SongData normalize(SongData data) {
        SongData normalized = new SongData(
                TextNormalizer.normalize(ARTIST_FIELD, data.artist()),
                TextNormalizer.normalize(TITLE_FIELD, data.title()),
                data.lengthSeconds(),
                data.labelIds());
        if (labelRepository.countByIds(normalized.labelIds()) != normalized.labelIds().size()) {
            throw new InvalidInputException(LABEL_IDS_FIELD, "contains a label that does not exist");
        }
        return normalized;
    }

    private static NotFoundException notFound(UUID id) {
        return new NotFoundException("Song " + id + " does not exist");
    }

    private static ConflictException duplicate(SongData data) {
        return new ConflictException(
                "A song with artist '" + data.artist() + "' and title '" + data.title() + "' already exists");
    }
}
