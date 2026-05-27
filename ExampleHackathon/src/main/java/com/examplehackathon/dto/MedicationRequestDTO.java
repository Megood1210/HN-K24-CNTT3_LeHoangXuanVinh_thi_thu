package com.examplehackathon.dto;

import com.examplehackathon.enums.MedicationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationRequestDTO {
    @NotBlank(message = "Tên thuốc không được để trống")
    private String name;

    @NotBlank(message = "Nhà sản xuất không được để trống")
    private String manufacturer;

    @Positive(message = "Giá phải lớn hơn 0")
    private Double price;

    private MedicationStatus status;
}