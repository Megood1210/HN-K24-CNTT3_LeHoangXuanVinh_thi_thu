package com.examplehackathon.dto;

import com.examplehackathon.enums.MedicationStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationResponseDTO {
    private Long id;

    private String name;

    private String manufacturer;

    private Double price;

    private MedicationStatus status;
}