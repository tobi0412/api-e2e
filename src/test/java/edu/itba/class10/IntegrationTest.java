package edu.itba.class10;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public abstract class IntegrationTest {

	@RegisterExtension
	protected static final WireMockExtension wireMock = WireMockExtension.newInstance()
			.options(options().dynamicPort().usingFilesUnderClasspath("wiremock")).build();

	@DynamicPropertySource
	static void exchangeApiProperties(final DynamicPropertyRegistry registry) {
		registry.add("exchange-api.http-providers[0].name", () -> "mock");
		registry.add("exchange-api.http-providers[0].api-key", () -> "dummyApiKey");
		registry.add("exchange-api.http-providers[0].base-url", wireMock::baseUrl);
	}

	@BeforeEach
	void setUp() {
		wireMock.resetAll();
	}

}
