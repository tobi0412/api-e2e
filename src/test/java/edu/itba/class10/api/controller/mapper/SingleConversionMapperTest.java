package edu.itba.class10.api.controller.mapper;

import edu.itba.class10.domain.entity.money.MoneyAmount;
import edu.itba.class10.domain.persistence.SingleConversionEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

class SingleConversionMapperTest {

	private final SingleConversionMapper mapper = new SingleConversionMapper();

	@Test
	void mapsDomainConversionsToResponse() {
		final var entity = new SingleConversionEntity(LocalDate.of(2026, 1, 15),
				MoneyAmount.create(edu.itba.class10.domain.entity.money.Currency.EUR, BigDecimal.valueOf(100)),
				MoneyAmount.create(edu.itba.class10.domain.entity.money.Currency.USD, BigDecimal.valueOf(102)));

		final var response = this.mapper.toResponse(List.of(entity));

		assertThat(response.getConversions(), hasSize(1));
		final var record = response.getConversions().getFirst();
		assertThat(record.getDate(), is(LocalDate.of(2026, 1, 15)));
		assertThat(record.getFrom().getCurrency(), is(edu.itba.class10.converter.api.domain.Currency.EUR));
		assertThat(record.getFrom().getAmount(), is(100.0));
		assertThat(record.getTo().getCurrency(), is(edu.itba.class10.converter.api.domain.Currency.USD));
		assertThat(record.getTo().getAmount(), is(102.0));
	}
}
