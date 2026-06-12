package edu.itba.class10.api.controller.mapper;

import edu.itba.class10.converter.api.domain.ConvertedAmount;
import edu.itba.class10.converter.api.domain.SingleConversionRecord;
import edu.itba.class10.converter.api.domain.SingleConversionRequest;
import edu.itba.class10.converter.api.domain.SingleConversionsResponse;
import edu.itba.class10.domain.entity.money.Currency;
import edu.itba.class10.domain.entity.money.MoneyAmount;
import edu.itba.class10.domain.persistence.SingleConversionEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class SingleConversionMapper {
	public MoneyAmount toMoneyAmount(final SingleConversionRequest request) {
		return MoneyAmount.create(Currency.valueOf(request.getFrom().name()), BigDecimal.valueOf(request.getAmount()));
	}

	public Currency toCurrency(final SingleConversionRequest request) {
		return Currency.valueOf(request.getTo().name());
	}

	public ConvertedAmount toConvertedAmount(final MoneyAmount result) {
		return new ConvertedAmount()
				.currency(edu.itba.class10.converter.api.domain.Currency.valueOf(result.currency().name()))
				.amount(result.amount().doubleValue());
	}

	public SingleConversionsResponse toResponse(final List<SingleConversionEntity> conversions) {
		final var records = conversions.stream().map(this::toRecord).toList();
		return new SingleConversionsResponse().conversions(records);
	}

	private SingleConversionRecord toRecord(final SingleConversionEntity entity) {
		return new SingleConversionRecord().date(entity.date()).from(this.toConvertedAmount(entity.from()))
				.to(this.toConvertedAmount(entity.to()));
	}
}
