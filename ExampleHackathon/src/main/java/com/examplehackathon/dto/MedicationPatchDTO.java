package com.examplehackathon.dto;

import com.examplehackathon.enums.MedicationStatus;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationPatchDTO {
    private String name;

    private String manufacturer;

    @Positive(message = "Giá phải lớn hơn 0")
    private Double price;

    private MedicationStatus status;
}