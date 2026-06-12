package edu.itba.class10.infrastructure.persistence.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@Document(collection = "single_conversions")
public class SingleConversionDocument {
	@MongoId
	private String id;
	@Indexed
	private String date;
	private String fromCurrency;
	private String toCurrency;
	private BigDecimal fromAmount;
	private BigDecimal toAmount;
}
