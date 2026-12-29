package com.mydeveloperplanet.musicbandapp.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;
import com.mydeveloperplanet.musicbandapp.repository.LabelRepository;
import com.mydeveloperplanet.musicbandapp.repository.SongRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SongServiceTest {

    private static final UUID SONG_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID LABEL_ID = UUID.fromString("00000000-0000-0000-0000-000000000002");
    private static final SongData DATA = new SongData("Chic", "Le Freak", 328, Set.of(LABEL_ID));
    private static final Song SONG = new Song(SONG_ID, "Chic", "Le Freak", 328, List.of(new Label(LABEL_ID, "disco")));

    @Mock
    private SongRepository songRepository;

    @Mock
    private LabelRepository labelRepository;

    @InjectMocks
    private SongService songService;

    @Test
    void shouldReturnAllSongs() {
        when(songRepository.findAll()).thenReturn(List.of(SONG));

        assertThat(songService.findAll()).containsExactly(SONG);
    }

    @Test
    void shouldReturnSongById() {
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));

        assertThat(songService.findById(SONG_ID)).isEqualTo(SONG);
    }

    @Test
    void shouldReportUnknownSong() {
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> songService.findById(SONG_ID))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Song " + SONG_ID + " does not exist");
    }

    @Test
    void shouldCreateSongWithTrimmedText() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.existsByArtistAndTitle("Chic", "Le Freak")).thenReturn(false);
        when(songRepository.insert(DATA)).thenReturn(SONG_ID);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));

        Song created = songService.create(new SongData(" Chic ", "\tLe Freak ", 328, Set.of(LABEL_ID)));

        assertThat(created).isEqualTo(SONG);
        verify(songRepository).insert(DATA);
    }

    @Test
    void shouldCreateSongWithoutLabels() {
        SongData data = new SongData("Chic", "Le Freak", 328, null);
        when(labelRepository.countByIds(Set.of())).thenReturn(0L);
        when(songRepository.existsByArtistAndTitle("Chic", "Le Freak")).thenReturn(false);
        when(songRepository.insert(data)).thenReturn(SONG_ID);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));

        assertThat(songService.create(data)).isEqualTo(SONG);
    }

    @Test
    void shouldRejectDuplicateSongOnCreate() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.existsByArtistAndTitle("Chic", "Le Freak")).thenReturn(true);

        assertThatThrownBy(() -> songService.create(DATA))
                .isInstanceOf(ConflictException.class)
                .hasMessage("A song with artist 'Chic' and title 'Le Freak' already exists");
        verify(songRepository, never()).insert(any());
    }

    @Test
    void shouldRejectUnknownLabel() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(0L);

        assertThatThrownBy(() -> songService.create(DATA))
                .isInstanceOfSatisfying(InvalidInputException.class, ex -> {
                    assertThat(ex.getField()).isEqualTo("label_ids");
                    assertThat(ex.getMessage()).isEqualTo("contains a label that does not exist");
                });
        verifyNoInteractions(songRepository);
    }

    @Test
    void shouldRejectBlankArtist() {
        assertThatThrownBy(() -> songService.create(new SongData(" ", "Le Freak", 328, Set.of())))
                .isInstanceOfSatisfying(InvalidInputException.class,
                        ex -> assertThat(ex.getField()).isEqualTo("artist"));
        verifyNoInteractions(songRepository, labelRepository);
    }

    @Test
    void shouldRejectBlankTitle() {
        assertThatThrownBy(() -> songService.create(new SongData("Chic", " ", 328, Set.of())))
                .isInstanceOfSatisfying(InvalidInputException.class,
                        ex -> assertThat(ex.getField()).isEqualTo("title"));
        verifyNoInteractions(songRepository, labelRepository);
    }

    @Test
    void shouldReportNotFoundWhenCreatedSongCannotBeRead() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.existsByArtistAndTitle("Chic", "Le Freak")).thenReturn(false);
        when(songRepository.insert(DATA)).thenReturn(SONG_ID);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> songService.create(DATA)).isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldUpdateSong() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));
        when(songRepository.existsByArtistAndTitleExcludingId("Chic", "Le Freak", SONG_ID)).thenReturn(false);
        when(songRepository.update(SONG_ID, DATA)).thenReturn(true);

        assertThat(songService.update(SONG_ID, new SongData("Chic ", " Le Freak", 328, Set.of(LABEL_ID))))
                .isEqualTo(SONG);
        verify(songRepository).update(SONG_ID, DATA);
    }

    @Test
    void shouldRejectUpdateOfUnknownSong() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> songService.update(SONG_ID, DATA)).isInstanceOf(NotFoundException.class);
        verify(songRepository, never()).update(any(), any());
    }

    @Test
    void shouldRejectUpdateToDuplicateSong() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));
        when(songRepository.existsByArtistAndTitleExcludingId("Chic", "Le Freak", SONG_ID)).thenReturn(true);

        assertThatThrownBy(() -> songService.update(SONG_ID, DATA)).isInstanceOf(ConflictException.class);
        verify(songRepository, never()).update(any(), any());
    }

    @Test
    void shouldReportNotFoundWhenSongDisappearsDuringUpdate() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG));
        when(songRepository.existsByArtistAndTitleExcludingId("Chic", "Le Freak", SONG_ID)).thenReturn(false);
        when(songRepository.update(SONG_ID, DATA)).thenReturn(false);

        assertThatThrownBy(() -> songService.update(SONG_ID, DATA)).isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldReportNotFoundWhenUpdatedSongCannotBeRead() {
        when(labelRepository.countByIds(Set.of(LABEL_ID))).thenReturn(1L);
        when(songRepository.findById(SONG_ID)).thenReturn(Optional.of(SONG), Optional.empty());
        when(songRepository.existsByArtistAndTitleExcludingId("Chic", "Le Freak", SONG_ID)).thenReturn(false);
        when(songRepository.update(SONG_ID, DATA)).thenReturn(true);

        assertThatThrownBy(() -> songService.update(SONG_ID, DATA)).isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldDeleteSong() {
        when(songRepository.deleteById(SONG_ID)).thenReturn(true);

        songService.delete(SONG_ID);

        verify(songRepository).deleteById(SONG_ID);
    }

    @Test
    void shouldRejectDeleteOfUnknownSong() {
        when(songRepository.deleteById(SONG_ID)).thenReturn(false);

        assertThatThrownBy(() -> songService.delete(SONG_ID)).isInstanceOf(NotFoundException.class);
    }
}
