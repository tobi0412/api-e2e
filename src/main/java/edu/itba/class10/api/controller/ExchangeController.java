package edu.itba.class10.api.controller;

import edu.itba.class10.ExchangeApi;
import edu.itba.class10.api.controller.mapper.SingleConversionMapper;
import edu.itba.class10.converter.api.domain.ConvertedAmount;
import edu.itba.class10.converter.api.domain.SingleConversionRequest;
import edu.itba.class10.converter.api.domain.SingleConversionsResponse;
import edu.itba.class10.domain.usecases.exchangerate.CurrencyConverter;
import edu.itba.class10.domain.usecases.exchangerate.GetSingleConversions;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ExchangeController implements ExchangeApi {

	private final CurrencyConverter currencyConverter;
	private final GetSingleConversions getSingleConversionsUseCase;
	private final SingleConversionMapper singleConversionMapper = new SingleConversionMapper();

	@Override
	@RequestMapping("v1/exchange/convert")
	public ResponseEntity<ConvertedAmount> convertToSingleCurrency(final SingleConversionRequest request) {
		final var moneyAmount = this.singleConversionMapper.toMoneyAmount(request);
		final var requestedCurrency = this.singleConversionMapper.toCurrency(request);
		final var result = this.currencyConverter.convert(moneyAmount, requestedCurrency);
		final var convertedAmount = this.singleConversionMapper.toConvertedAmount(result);
		return ResponseEntity.ok(convertedAmount);
	}

	@Override
	@GetMapping("v1/exchange/conversions")
	public ResponseEntity<SingleConversionsResponse> getSingleConversions() {
		final var conversions = this.getSingleConversionsUseCase.getAll();
		return ResponseEntity.ok(this.singleConversionMapper.toResponse(conversions));
	}

}
