package edu.itba.class10;

import edu.itba.class10.boot.Application;
import edu.itba.class10.converter.api.domain.ConvertedAmount;
import edu.itba.class10.converter.api.domain.Currency;
import edu.itba.class10.converter.api.domain.SingleConversionRequest;
import edu.itba.class10.converter.api.domain.SingleConversionsResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

@ActiveProfiles("sql")
@AutoConfigureTestDatabase
@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
		properties = "spring.cloud.config.enabled=false")
class SingleConversionsApiIT extends IntegrationTest {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void persistsConversionAndReturnsItInListing() {
		final var request = new SingleConversionRequest().from(Currency.EUR).to(Currency.USD).amount(100.0);

		final var convertResponse = this.restTemplate.postForEntity("/api/v1/exchange/convert", request,
				ConvertedAmount.class);
		assertThat(convertResponse.getStatusCode(), is(HttpStatus.OK));

		final var listResponse = this.restTemplate.getForEntity("/api/v1/exchange/conversions",
				SingleConversionsResponse.class);
		assertThat(listResponse.getStatusCode(), is(HttpStatus.OK));

		final var conversions = listResponse.getBody().getConversions();
		assertThat(conversions, hasSize(1));
		final var conversion = conversions.getFirst();
		assertThat(conversion.getDate(), is(notNullValue()));
		assertThat(conversion.getFrom().getCurrency(), is(Currency.EUR));
		assertThat(conversion.getFrom().getAmount(), is(100.0));
		assertThat(conversion.getTo().getCurrency(), is(Currency.USD));
		assertThat(conversion.getTo().getAmount(), is(10200.0));
	}
}
