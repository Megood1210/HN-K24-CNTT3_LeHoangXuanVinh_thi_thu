package com.examplehackathon.entity;

import com.examplehackathon.enums.MedicationStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String manufacturer;

    private Double price;

    @Enumerated(EnumType.STRING)
    private MedicationStatus status;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}