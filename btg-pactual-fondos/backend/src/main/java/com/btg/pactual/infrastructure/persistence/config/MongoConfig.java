package com.btg.pactual.infrastructure.persistence.config;

import com.btg.pactual.infrastructure.persistence.converter.BigDecimalToMoneyConverter;
import com.btg.pactual.infrastructure.persistence.converter.IntegerToMoneyConverter;
import com.btg.pactual.infrastructure.persistence.converter.StringToNotificationPreferenceConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;
import java.util.Arrays;

@Configuration
public class MongoConfig {
    @Bean
    public MongoCustomConversions customConversions() {
        return new MongoCustomConversions(Arrays.asList(
                new IntegerToMoneyConverter(),
                new BigDecimalToMoneyConverter(),
                new StringToNotificationPreferenceConverter()
        ));
    }
}

