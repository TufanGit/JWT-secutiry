package com.hcl.payment.exception;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	// Custom business exception
	@ExceptionHandler(CustomException.class)
	public ResponseEntity<ErrorResponse> handleCustomException(CustomException ex) {

		log.error("Business Exception occurred", ex);

		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), ex.getStatus(), ex.getMessage());

		return ResponseEntity.status(ex.getStatus()).body(response);

	}

	// Any unknown exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleException(Exception ex) {

		log.error("Unexpected Exception occurred", ex);

		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), 500, "Internal server error");

		return ResponseEntity.status(500).body(response);

	}

}
