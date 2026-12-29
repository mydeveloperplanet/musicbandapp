package com.mydeveloperplanet.musicbandapp.service;

import java.util.List;
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.repository.LabelRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LabelService {

    static final String NAME_FIELD = "name";

    private final LabelRepository labelRepository;

    public LabelService(LabelRepository labelRepository) {
        this.labelRepository = labelRepository;
    }

    @Transactional(readOnly = true)
    public List<Label> findAll() {
        return labelRepository.findAll();
    }

    @Transactional
    public Label create(String name) {
        String normalizedName = TextNormalizer.normalize(NAME_FIELD, name);
        if (labelRepository.existsByName(normalizedName)) {
            throw duplicateName(normalizedName);
        }
        return labelRepository.insert(normalizedName);
    }

    @Transactional
    public Label rename(UUID id, String name) {
        String normalizedName = TextNormalizer.normalize(NAME_FIELD, name);
        if (labelRepository.findById(id).isEmpty()) {
            throw notFound(id);
        }
        if (labelRepository.existsByNameExcludingId(normalizedName, id)) {
            throw duplicateName(normalizedName);
        }
        return labelRepository.update(id, normalizedName).orElseThrow(() -> notFound(id));
    }

    @Transactional
    public void delete(UUID id) {
        if (labelRepository.findById(id).isEmpty()) {
            throw notFound(id);
        }
        if (labelRepository.isInUse(id)) {
            throw new ConflictException("Label " + id + " is used by one or more songs and cannot be deleted");
        }
        if (!labelRepository.deleteById(id)) {
            throw notFound(id);
        }
    }

    private static NotFoundException notFound(UUID id) {
        return new NotFoundException("Label " + id + " does not exist");
    }

    private static ConflictException duplicateName(String name) {
        return new ConflictException("A label with name '" + name + "' already exists");
    }
}
