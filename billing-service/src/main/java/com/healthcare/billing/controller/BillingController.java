package com.healthcare.billing.controller;

import com.healthcare.billing.entity.Bill;
import com.healthcare.billing.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bills")
public class BillingController {

	@Autowired
	private BillingService billingService;

	// POST - create a new bill
	@PostMapping
	public Bill createBill(@RequestBody Bill bill) {
		return billingService.createBill(bill);
	}

	// GET - all bills
	@GetMapping
	public List<Bill> getAllBills() {
		return billingService.getAllBills();
	}

	// GET - bill by ID
	@GetMapping("/{id}")
	public ResponseEntity<Bill> getBillById(@PathVariable Long id) {
		return billingService.getBillById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// GET - bills by patient ID
	@GetMapping("/patient/{patientId}")
	public List<Bill> getBillsByPatientId(@PathVariable Long patientId) {
		return billingService.getBillsByPatientId(patientId);
	}

	// PUT - mark bill as paid
	@PutMapping("/{id}/pay")
	public ResponseEntity<Bill> payBill(@PathVariable Long id) {
		return ResponseEntity.ok(billingService.payBill(id));
	}

	// DELETE - delete bill
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
		billingService.deleteBill(id);
		return ResponseEntity.noContent().build();
	}

	// PUT - update bill details
	@PutMapping("/{id}")
	public ResponseEntity<Bill> updateBill(@PathVariable Long id, @RequestBody Bill bill) {
		return ResponseEntity.ok(billingService.updateBill(id, bill));
	}
}