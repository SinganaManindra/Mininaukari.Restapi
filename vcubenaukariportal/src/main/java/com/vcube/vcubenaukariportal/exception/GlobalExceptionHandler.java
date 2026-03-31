package com.vcube.vcubenaukariportal.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DuplicateApplicationException.class)
	public ResponseEntity<?> handleDuplicate(DuplicateApplicationException ex) {
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
}
