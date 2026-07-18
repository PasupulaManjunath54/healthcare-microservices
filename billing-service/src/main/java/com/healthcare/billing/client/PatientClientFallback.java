package com.healthcare.billing.client;

import com.healthcare.billing.dto.PatientResponse;
import org.springframework.stereotype.Component;

@Component
public class PatientClientFallback implements PatientClient {

    @Override
    public PatientResponse getPatientById(Long id) {
        // Return a default response when patient-service is down
        PatientResponse fallback = new PatientResponse();
        fallback.setId(id);
        fallback.setName("Patient Service Unavailable");
        fallback.setEmail("N/A");
        fallback.setPhone("N/A");
        fallback.setDisease("N/A");
        return fallback;
    }
}