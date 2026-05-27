package com.examplehackathon.repository;

import com.examplehackathon.entity.Medication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    Page<Medication> findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
            String name,
            String manufacturer,
            Pageable pageable
    );

    Page<Medication> findByIsDeletedFalse(Pageable pageable);
}