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
import java.util.UUID;

import com.mydeveloperplanet.musicbandapp.domain.Label;
import com.mydeveloperplanet.musicbandapp.repository.LabelRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LabelServiceTest {

    private static final UUID ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final Label FUNK = new Label(ID, "funk");

    @Mock
    private LabelRepository labelRepository;

    @InjectMocks
    private LabelService labelService;

    @Test
    void shouldReturnAllLabels() {
        when(labelRepository.findAll()).thenReturn(List.of(FUNK));

        assertThat(labelService.findAll()).containsExactly(FUNK);
    }

    @Test
    void shouldCreateLabelWithTrimmedName() {
        when(labelRepository.existsByName("funk")).thenReturn(false);
        when(labelRepository.insert("funk")).thenReturn(FUNK);

        assertThat(labelService.create("  funk ")).isEqualTo(FUNK);
    }

    @Test
    void shouldRejectDuplicateNameOnCreate() {
        when(labelRepository.existsByName("funk")).thenReturn(true);

        assertThatThrownBy(() -> labelService.create("funk"))
                .isInstanceOf(ConflictException.class)
                .hasMessage("A label with name 'funk' already exists");
        verify(labelRepository, never()).insert(any());
    }

    @Test
    void shouldRejectBlankNameOnCreate() {
        assertThatThrownBy(() -> labelService.create(" \t "))
                .isInstanceOfSatisfying(InvalidInputException.class,
                        ex -> assertThat(ex.getField()).isEqualTo("name"));
        verifyNoInteractions(labelRepository);
    }

    @Test
    void shouldRenameLabel() {
        Label disco = new Label(ID, "disco");
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.existsByNameExcludingId("disco", ID)).thenReturn(false);
        when(labelRepository.update(ID, "disco")).thenReturn(Optional.of(disco));

        assertThat(labelService.rename(ID, " disco ")).isEqualTo(disco);
    }

    @Test
    void shouldRejectRenameOfUnknownLabel() {
        when(labelRepository.findById(ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> labelService.rename(ID, "disco"))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Label " + ID + " does not exist");
        verify(labelRepository, never()).update(any(), any());
    }

    @Test
    void shouldRejectRenameToNameOfOtherLabel() {
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.existsByNameExcludingId("disco", ID)).thenReturn(true);

        assertThatThrownBy(() -> labelService.rename(ID, "disco"))
                .isInstanceOf(ConflictException.class)
                .hasMessage("A label with name 'disco' already exists");
        verify(labelRepository, never()).update(any(), any());
    }

    @Test
    void shouldReportNotFoundWhenLabelDisappearsDuringRename() {
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.existsByNameExcludingId("disco", ID)).thenReturn(false);
        when(labelRepository.update(ID, "disco")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> labelService.rename(ID, "disco")).isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldDeleteUnusedLabel() {
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.isInUse(ID)).thenReturn(false);
        when(labelRepository.deleteById(ID)).thenReturn(true);

        labelService.delete(ID);

        verify(labelRepository).deleteById(ID);
    }

    @Test
    void shouldRejectDeleteOfUnknownLabel() {
        when(labelRepository.findById(ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> labelService.delete(ID)).isInstanceOf(NotFoundException.class);
        verify(labelRepository, never()).deleteById(any());
    }

    @Test
    void shouldRejectDeleteOfLabelInUse() {
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.isInUse(ID)).thenReturn(true);

        assertThatThrownBy(() -> labelService.delete(ID))
                .isInstanceOf(ConflictException.class)
                .hasMessage("Label " + ID + " is used by one or more songs and cannot be deleted");
        verify(labelRepository, never()).deleteById(any());
    }

    @Test
    void shouldReportNotFoundWhenLabelDisappearsDuringDelete() {
        when(labelRepository.findById(ID)).thenReturn(Optional.of(FUNK));
        when(labelRepository.isInUse(ID)).thenReturn(false);
        when(labelRepository.deleteById(ID)).thenReturn(false);

        assertThatThrownBy(() -> labelService.delete(ID)).isInstanceOf(NotFoundException.class);
    }
}
