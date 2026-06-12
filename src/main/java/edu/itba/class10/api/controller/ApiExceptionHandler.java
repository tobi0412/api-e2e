package edu.itba.class10.api.controller;

import edu.itba.class10.converter.api.domain.ErrorResponse;
import edu.itba.class10.domain.exception.ExchangeRateUnavailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(ExchangeRateUnavailableException.class)
	public ResponseEntity<ErrorResponse> handleExchangeRateUnavailable(final ExchangeRateUnavailableException e) {
		final var error = new ErrorResponse("EXCHANGE_RATE_UNAVAILABLE", e.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
