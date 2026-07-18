package com.healthcare.billing.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthcare.billing.dto.PatientResponse;

@FeignClient(name = "patient-service")
public interface PatientClient {
	
	@GetMapping("/patients/{id}")
	PatientResponse getPatientById(@PathVariable Long id);
}
