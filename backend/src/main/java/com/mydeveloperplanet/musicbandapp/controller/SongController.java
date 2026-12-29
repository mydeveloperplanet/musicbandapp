package com.mydeveloperplanet.musicbandapp.controller;

import java.net.URI;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.controller.api.SongsApi;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongListDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.SongRequestDto;
import com.mydeveloperplanet.musicbandapp.domain.Song;
import com.mydeveloperplanet.musicbandapp.service.SongService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
class SongController implements SongsApi {

    private final SongService songService;

    SongController(SongService songService) {
        this.songService = songService;
    }

    @Override
    public ResponseEntity<SongListDto> listSongs() {
        return ResponseEntity.ok(DtoMapper.toSongListDto(songService.findAll()));
    }

    @Override
    public ResponseEntity<SongDto> createSong(SongRequestDto songRequestDto) {
        Song song = songService.create(DtoMapper.toDomain(songRequestDto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(song.id())
                .toUri();
        return ResponseEntity.created(location).body(DtoMapper.toDto(song));
    }

    @Override
    public ResponseEntity<SongDto> getSong(UUID songId) {
        return ResponseEntity.ok(DtoMapper.toDto(songService.findById(songId)));
    }

    @Override
    public ResponseEntity<SongDto> updateSong(UUID songId, SongRequestDto songRequestDto) {
        return ResponseEntity.ok(DtoMapper.toDto(songService.update(songId, DtoMapper.toDomain(songRequestDto))));
    }

    @Override
    public ResponseEntity<Void> deleteSong(UUID songId) {
        songService.delete(songId);
        return ResponseEntity.noContent().build();
    }
}
