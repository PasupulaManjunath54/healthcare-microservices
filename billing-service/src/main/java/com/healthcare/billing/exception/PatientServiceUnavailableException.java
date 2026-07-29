package com.healthcare.billing.exception;

public class PatientServiceUnavailableException extends RuntimeException{
	public PatientServiceUnavailableException(String message) {
		super(message);
	}
}
