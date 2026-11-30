package com.example.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 1. Validation Exception
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse> handleValidationException(MethodArgumentNotValidException ex) {

		Map<String, String> errors = new HashMap<>();

		for (var error : ex.getBindingResult().getFieldErrors()) {

			errors.put(error.getField(), error.getDefaultMessage());
		}

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Validation failed",
				errors);

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	// 2. Constraint Violation Exception
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiResponse> handleConstraintViolationException(ConstraintViolationException ex) {

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),
				"Constraint validation failed", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	// 3. Invalid JSON Exception
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse> handleInvalidJsonException(HttpMessageNotReadableException ex) {

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),
				"Invalid JSON request or data format", null);

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	// 4. Data Integrity Exception
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiResponse> handleDataIntegrityException(DataIntegrityViolationException ex) {

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(),
				"Database constraint violation", null);

		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	// 5. Response Status Exception
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ApiResponse> handleResponseStatusException(ResponseStatusException ex) {

		HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());

		ApiResponse response = new ApiResponse(LocalDateTime.now(), status.value(), ex.getReason(), null);

		return new ResponseEntity<>(response, status);
	}

	// 6. Method Not Allowed Exception
	@ExceptionHandler(org.springframework.web.HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ApiResponse> handleMethodNotAllowedException(
			org.springframework.web.HttpRequestMethodNotSupportedException ex) {

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.METHOD_NOT_ALLOWED.value(),
				"HTTP method is not allowed", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.METHOD_NOT_ALLOWED);
	}

	// 7. Unexpected Exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse> handleGlobalException(Exception ex) {

		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Something went wrong. Please try again later", null);

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}