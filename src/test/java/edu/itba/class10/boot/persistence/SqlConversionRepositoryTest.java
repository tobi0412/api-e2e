package edu.itba.class10.boot.persistence;

import edu.itba.class10.domain.entity.money.Currency;
import edu.itba.class10.domain.entity.money.MoneyAmount;
import edu.itba.class10.domain.persistence.SingleConversionEntity;
import edu.itba.class10.infrastructure.persistence.relational.SqlExchangePersistence;
import edu.itba.testsupport.SqlPersistenceTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;

@DataJpaTest
@ActiveProfiles("sql")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ContextConfiguration(classes = SqlPersistenceTestConfig.class)
class SqlConversionRepositoryTest {

	@Autowired
	private SqlExchangePersistence sqlExchangePersistence;

	@Test
	void savesConversionEntity() {
		final var fromAmount = MoneyAmount.create(Currency.USD, BigDecimal.valueOf(100));
		final var toAmount = MoneyAmount.create(Currency.EUR, BigDecimal.valueOf(90));
		final var singleConversionEntity = new SingleConversionEntity(LocalDate.of(2025, 10, 28), fromAmount, toAmount);

		this.sqlExchangePersistence.save(singleConversionEntity);

		final var persisted = this.sqlExchangePersistence.findAll();
		assertThat(persisted, contains(singleConversionEntity));
	}

	@Test
	void findsAllPersistedConversions() {
		final var first = new SingleConversionEntity(LocalDate.of(2025, 10, 28),
				MoneyAmount.create(Currency.USD, BigDecimal.valueOf(100)),
				MoneyAmount.create(Currency.EUR, BigDecimal.valueOf(90)));
		final var second = new SingleConversionEntity(LocalDate.of(2025, 10, 29),
				MoneyAmount.create(Currency.EUR, BigDecimal.valueOf(50)),
				MoneyAmount.create(Currency.USD, BigDecimal.valueOf(55)));
		this.sqlExchangePersistence.save(first);
		this.sqlExchangePersistence.save(second);

		final var all = this.sqlExchangePersistence.findAll();

		assertThat(all, hasSize(2));
		assertThat(all, contains(first, second));
	}
}
