package com.healthcare.billing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;      // links to patient-service
    private String patientName;  // fetched from patient-service
    private String treatment;
    private Double amount;
    private String status;       // PAID or UNPAID
}