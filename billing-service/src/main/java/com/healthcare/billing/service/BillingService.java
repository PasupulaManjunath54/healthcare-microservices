package com.healthcare.billing.service;

import com.healthcare.billing.client.PatientClient;
import com.healthcare.billing.dto.PatientResponse;
import com.healthcare.billing.entity.Bill;
import com.healthcare.billing.exception.BillNotFoundException;
import com.healthcare.billing.repository.BillRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
public class BillingService {

	@Autowired
	private BillRepository billRepository;

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private PatientClient patientClient;

	// URL to call patient-service via API Gateway
//    private static final String PATIENT_SERVICE_URL =
//        "http://localhost:8080/patients/";

	// Create bill — fetches patient name from patient-service
//	@CircuitBreaker(name = "patient-service", fallbackMethod = "createBillFallback")
//    public Bill createBill(Bill bill) {
//        PatientResponse patient = restTemplate.getForObject(
//            PATIENT_SERVICE_URL + bill.getPatientId(),
//            PatientResponse.class
//        );
//    	PatientResponse patient = patientClient.getPatientById(bill.getPatientId());
//    	log.info("PatientResponse>>>>>>"+patient);
//    	 if (patient != null && !patient.getName().equals("Patient Service Unavailable")) {
//    	        bill.setPatientName(patient.getName());
//    	    } else {
//    	        bill.setPatientName("Unknown — patient-service down");
//    	    }
//
//        bill.setStatus("UNPAID");
//        return billRepository.save(bill);
//    }

	@CircuitBreaker(name = "patient-service", fallbackMethod = "createBillFallback")
	public Bill createBill(Bill bill) {
	    System.out.println("BEFORE Feign call: " + Thread.currentThread());
	    
	    // This will throw exception if patient-service is down
	    // Circuit breaker RECORDS this as a failure
	    PatientResponse patient = patientClient.getPatientById(bill.getPatientId());
	    
	    System.out.println("AFTER Feign call: " + Thread.currentThread());
	    
	    log.info("PatientResponse>>>>>>" + patient);
	    bill.setPatientName(patient.getName());
	    bill.setStatus("UNPAID");
	    return billRepository.save(bill);
	}

	// Called only after circuit breaker records the failure
	public Bill createBillFallback(Bill bill, Throwable t) { // ← use Throwable not Exception
		log.error("Fallback triggered: " + t.getMessage());
		bill.setPatientName("Unknown — patient-service down");
		bill.setStatus("UNPAID");
		return billRepository.save(bill);
	}

	// Get all bills
	public List<Bill> getAllBills() {
		return billRepository.findAll();
	}

	// Get bill by ID
	public Optional<Bill> getBillById(Long id) {
		return billRepository.findById(id);
	}

	// Get bills by patient ID
	public List<Bill> getBillsByPatientId(Long patientId) {
		return billRepository.findByPatientId(patientId);
	}

	// Mark bill as paid
	public Bill payBill(Long id) {
		Bill bill = billRepository.findById(id).orElseThrow(() -> new BillNotFoundException("Bill not found with id: " + id));
		bill.setStatus("PAID");
		return billRepository.save(bill);
	}

	// Delete bill
	public void deleteBill(Long id) {
		billRepository.deleteById(id);
	}

	// Update bill
	public Bill updateBill(Long id, Bill updatedBill) {
		Bill existingBill = billRepository.findById(id)
			    .orElseThrow(() -> new BillNotFoundException("Bill not found with id: " + id));

		existingBill.setTreatment(updatedBill.getTreatment());
		existingBill.setAmount(updatedBill.getAmount());
		existingBill.setStatus(updatedBill.getStatus());

		return billRepository.save(existingBill);
	}
}