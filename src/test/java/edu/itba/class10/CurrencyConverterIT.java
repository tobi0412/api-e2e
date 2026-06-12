package edu.itba.class10;

import edu.itba.class10.boot.Application;
import edu.itba.class10.domain.entity.money.Currency;
import edu.itba.class10.domain.entity.money.MoneyAmount;
import edu.itba.class10.domain.persistence.ExchangePersistence;
import edu.itba.class10.domain.usecases.exchangerate.CurrencyConverter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@ActiveProfiles("sql")
@AutoConfigureTestDatabase
@SpringBootTest(classes = Application.class, properties = "spring.cloud.config.enabled=false")
class CurrencyConverterIT extends IntegrationTest {

	@Autowired
	private CurrencyConverter currencyConverter;

	@Autowired
	private ExchangePersistence exchangePersistence;

	@Test
	void convertsAndPersistsSingleConversion() {
		final var moneyAmount = MoneyAmount.create(Currency.EUR, 100);

		final var result = this.currencyConverter.convertAndRecord(moneyAmount, Currency.USD);

		assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));

		final var persisted = this.exchangePersistence.findAll();
		assertThat(persisted, hasSize(1));
		assertThat(persisted.getFirst().from(), is(MoneyAmount.create(Currency.EUR, 100)));
		assertThat(persisted.getFirst().to(), is(MoneyAmount.create(Currency.USD, 10200)));
	}
}
