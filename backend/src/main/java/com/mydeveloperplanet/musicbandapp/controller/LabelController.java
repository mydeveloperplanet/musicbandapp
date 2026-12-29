package com.mydeveloperplanet.musicbandapp.controller;

import java.net.URI;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.controller.api.LabelsApi;
import com.mydeveloperplanet.musicbandapp.controller.dto.LabelDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.LabelListDto;
import com.mydeveloperplanet.musicbandapp.controller.dto.LabelRequestDto;
import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.service.LabelService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
class LabelController implements LabelsApi {

    private final LabelService labelService;

    LabelController(LabelService labelService) {
        this.labelService = labelService;
    }

    @Override
    public ResponseEntity<LabelListDto> listLabels() {
        return ResponseEntity.ok(DtoMapper.toLabelListDto(labelService.findAll()));
    }

    @Override
    public ResponseEntity<LabelDto> createLabel(LabelRequestDto labelRequestDto) {
        Label label = labelService.create(labelRequestDto.getName());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(label.id())
                .toUri();
        return ResponseEntity.created(location).body(DtoMapper.toDto(label));
    }

    @Override
    public ResponseEntity<LabelDto> updateLabel(UUID labelId, LabelRequestDto labelRequestDto) {
        return ResponseEntity.ok(DtoMapper.toDto(labelService.rename(labelId, labelRequestDto.getName())));
    }

    @Override
    public ResponseEntity<Void> deleteLabel(UUID labelId) {
        labelService.delete(labelId);
        return ResponseEntity.noContent().build();
    }
}
