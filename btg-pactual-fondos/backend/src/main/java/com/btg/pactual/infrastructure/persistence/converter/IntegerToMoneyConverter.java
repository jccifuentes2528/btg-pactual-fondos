package com.btg.pactual.infrastructure.persistence.converter;

import com.btg.pactual.domain.valueobject.Money;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@ReadingConverter
public class IntegerToMoneyConverter implements Converter<Integer, Money> {
    @Override
    public Money convert(Integer source) {
        return source == null ? null : Money.of(BigDecimal.valueOf(source));
    }
}
