package edu.itba.class10;

import edu.itba.class10.application.usecase.GetSingleConversionsImpl;
import edu.itba.class10.domain.entity.money.Currency;
import edu.itba.class10.domain.entity.money.MoneyAmount;
import edu.itba.class10.domain.persistence.ExchangePersistence;
import edu.itba.class10.domain.persistence.SingleConversionEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetSingleConversionsTest {

	@Mock
	private ExchangePersistence exchangePersistence;

	@Test
	void returnsAllPersistedConversions() {
		final var entity = new SingleConversionEntity(LocalDate.of(2026, 1, 15),
				MoneyAmount.create(Currency.EUR, BigDecimal.valueOf(100)),
				MoneyAmount.create(Currency.USD, BigDecimal.valueOf(102)));
		when(this.exchangePersistence.findAll()).thenReturn(List.of(entity));

		final var useCase = new GetSingleConversionsImpl(this.exchangePersistence);

		assertThat(useCase.getAll(), contains(entity));
	}
}
