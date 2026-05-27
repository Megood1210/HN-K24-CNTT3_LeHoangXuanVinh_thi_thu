package com.examplehackathon.service.impl;

import com.examplehackathon.dto.MedicationPatchDTO;
import com.examplehackathon.dto.MedicationRequestDTO;
import com.examplehackathon.dto.MedicationResponseDTO;
import com.examplehackathon.entity.Medication;
import com.examplehackathon.exception.ResourceNotFoundException;
import com.examplehackathon.repository.MedicationRepository;
import com.examplehackathon.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {
    private final MedicationRepository medicationRepository;

    @Override
    public MedicationResponseDTO createMedication(MedicationRequestDTO requestDTO) {
        Medication medication = Medication.builder().name(requestDTO.getName()).manufacturer(requestDTO.getManufacturer()).price(requestDTO.getPrice()).status(requestDTO.getStatus()).isDeleted(false).build();

        Medication saved = medicationRepository.save(medication);

        return mapToResponse(saved);
    }

    @Override
    public Page<MedicationResponseDTO> getAllMedications(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Medication> medications;

        if (keyword != null && !keyword.trim().isEmpty()) {
            medications = medicationRepository.findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(keyword, keyword, pageable);
        } else {

            medications = medicationRepository.findByIsDeletedFalse(pageable);
        }

        return medications.map(this::mapToResponse);
    }

    @Override
    public MedicationResponseDTO updateMedication(Long id, MedicationRequestDTO requestDTO) {
        Medication medication = medicationRepository.findById(id).filter(m -> !m.getIsDeleted()).orElseThrow(() -> new ResourceNotFoundException("Medication not found with id: " + id));

        medication.setName(requestDTO.getName());
        medication.setManufacturer(requestDTO.getManufacturer());
        medication.setPrice(requestDTO.getPrice());
        medication.setStatus(requestDTO.getStatus());

        Medication updated = medicationRepository.save(medication);

        return mapToResponse(updated);
    }

    @Override
    public MedicationResponseDTO patchMedication(Long id, MedicationPatchDTO patchDTO) {
        Medication medication = medicationRepository.findById(id).filter(m -> !m.getIsDeleted()).orElseThrow(() -> new ResourceNotFoundException("Medication not found with id: " + id));

        if (patchDTO.getName() != null) {
            medication.setName(patchDTO.getName());
        }

        if (patchDTO.getManufacturer() != null) {

            medication.setManufacturer(patchDTO.getManufacturer());
        }

        if (patchDTO.getPrice() != null) {
            medication.setPrice(patchDTO.getPrice());
        }

        if (patchDTO.getStatus() != null) {
            medication.setStatus(patchDTO.getStatus());
        }

        Medication updated = medicationRepository.save(medication);

        return mapToResponse(updated);
    }

    @Override
    public void deleteMedication(Long id) {
        Medication medication = medicationRepository.findById(id).filter(m -> !m.getIsDeleted()).orElseThrow(() -> new ResourceNotFoundException("Medication not found with id: " + id));

        medication.setIsDeleted(true);

        medicationRepository.save(medication);
    }

    private MedicationResponseDTO mapToResponse(Medication medication) {
        return MedicationResponseDTO.builder().id(medication.getId()).name(medication.getName()).manufacturer(medication.getManufacturer()).price(medication.getPrice()).status(medication.getStatus()).build();
    }
}