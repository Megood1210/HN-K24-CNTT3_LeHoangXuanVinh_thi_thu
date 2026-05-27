package com.examplehackathon.controller;

import com.examplehackathon.dto.MedicationPatchDTO;
import com.examplehackathon.dto.MedicationRequestDTO;
import com.examplehackathon.dto.MedicationResponseDTO;
import com.examplehackathon.service.MedicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/medications")
@RequiredArgsConstructor
public class MedicationController {
    private final MedicationService medicationService;

    @PostMapping
    public MedicationResponseDTO createMedication(@Valid @RequestBody MedicationRequestDTO requestDTO) {
        return medicationService.createMedication(requestDTO);
    }

    @GetMapping
    public Page<MedicationResponseDTO> getAllMedications(@RequestParam(required = false) String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return medicationService.getAllMedications(keyword, page, size);
    }

    @PutMapping("/{id}")
    public MedicationResponseDTO updateMedication(@PathVariable Long id, @Valid @RequestBody MedicationRequestDTO requestDTO) {
        return medicationService.updateMedication(id, requestDTO);
    }

    @PatchMapping("/{id}")
    public MedicationResponseDTO patchMedication(@PathVariable Long id, @Valid @RequestBody MedicationPatchDTO patchDTO) {
        return medicationService.patchMedication(id, patchDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteMedication(@PathVariable Long id) {
        medicationService.deleteMedication(id);

        return "Delete medication success";
    }
}