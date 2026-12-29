package com.mydeveloperplanet.musicbandapp.controller;

import java.util.List;

import com.mydeveloperplanet.musicbandapp.controller.dto.LabelDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.LabelListDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongListDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongRequestDto;
import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.domain.SongData;

final class DtoMapper {

    private DtoMapper() {
    }

    static LabelDto toDto(Label label) {
        return new LabelDto(label.id(), label.name());
    }

    static LabelListDto toLabelListDto(List<Label> labels) {
        return new LabelListDto(labels.stream().map(DtoMapper::toDto).toList());
    }

    static SongDto toDto(Song song) {
        return new SongDto(song.id(), song.artist(), song.title(), song.lengthSeconds(),
                song.labels().stream().map(DtoMapper::toDto).toList());
    }

    static SongListDto toSongListDto(List<Song> songs) {
        return new SongListDto(songs.stream().map(DtoMapper::toDto).toList());
    }

    static SongData toDomain(SongRequestDto request) {
        return new SongData(request.getArtist(), request.getTitle(), request.getLengthSeconds(),
                request.getLabelIds());
    }
}
