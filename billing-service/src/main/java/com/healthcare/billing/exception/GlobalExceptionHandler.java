package com.healthcare.billing.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BillNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleBillNotFound(BillNotFoundException ex, WebRequest request) {
		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found",
				ex.getMessage(), request.getDescription(false));
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PatientServiceUnavailableException.class)
	public ResponseEntity<ErrorResponse> handlePatientServiceDown(PatientServiceUnavailableException ex,WebRequest request){
		ErrorResponse response = new ErrorResponse(LocalDateTime.now(),HttpStatus.SERVICE_UNAVAILABLE.value(),"Service Unavailable",ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(response,HttpStatus.SERVICE_UNAVAILABLE);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex,WebRequest request){
		ErrorResponse response = new ErrorResponse(LocalDateTime.now(),  HttpStatus.INTERNAL_SERVER_ERROR.value(),"Internal Server Error","Something went wrong. Please try again later.",request.getDescription(false));
		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);	}
}
