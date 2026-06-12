package edu.itba.class10.domain.exception;

import edu.itba.class10.domain.entity.money.Currency;

public class ExchangeRateUnavailableException extends RuntimeException {

	public ExchangeRateUnavailableException(final Currency currency) {
		super("No exchange rate available for currency " + currency);
	}
}
