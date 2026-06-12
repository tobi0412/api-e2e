package edu.itba.class10.domain.model;

import edu.itba.class10.domain.entity.money.Currency;
import edu.itba.class10.domain.exception.ExchangeRateUnavailableException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExchangeRateResponse {

	private Map<Currency, Double> data;

	public static ExchangeRateResponse empty() {
		return new ExchangeRateResponse(Map.of());
	}

	public double getExchange(final Currency toCurrency) {
		final var rate = this.data.get(toCurrency);
		if (rate == null) {
			throw new ExchangeRateUnavailableException(toCurrency);
		}
		return rate;
	}
}
