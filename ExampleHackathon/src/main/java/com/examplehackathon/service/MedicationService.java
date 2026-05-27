package com.examplehackathon.service;

import com.examplehackathon.dto.MedicationPatchDTO;
import com.examplehackathon.dto.MedicationRequestDTO;
import com.examplehackathon.dto.MedicationResponseDTO;
import org.springframework.data.domain.Page;

public interface MedicationService {
    MedicationResponseDTO createMedication(MedicationRequestDTO requestDTO);

    Page<MedicationResponseDTO> getAllMedications(String keyword, int page, int size);

    MedicationResponseDTO updateMedication(Long id, MedicationRequestDTO requestDTO);

    MedicationResponseDTO patchMedication(Long id, MedicationPatchDTO patchDTO);

    void deleteMedication(Long id);
}