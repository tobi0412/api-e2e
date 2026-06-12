package edu.itba.testsupport;

import edu.itba.class10.infrastructure.persistence.relational.SingleConversionJpaRepository;
import edu.itba.class10.infrastructure.persistence.relational.SingleConversionSqlEntity;
import edu.itba.class10.infrastructure.persistence.relational.SingleConversionSqlMapper;
import edu.itba.class10.infrastructure.persistence.relational.SqlExchangePersistence;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootConfiguration
@EntityScan(basePackageClasses = SingleConversionSqlEntity.class)
@EnableJpaRepositories(basePackageClasses = SingleConversionJpaRepository.class)
@Import({SqlExchangePersistence.class, SingleConversionSqlMapper.class})
public class SqlPersistenceTestConfig {
}
