package com.healthcare.billing.dto;

import lombok.Data;

@Data
public class PatientResponse {
    private Long id;
    private Long patientId;
    private String name;
    private String email;
    private String phone;
    private String disease;
}