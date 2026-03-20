package com.btg.pactual.infrastructure.persistence.converter;

import com.btg.pactual.domain.valueobject.NotificationPreference;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
public class StringToNotificationPreferenceConverter implements Converter<String, NotificationPreference> {
    @Override
    public NotificationPreference convert(String source) {
        // Como en el script de MongoDB pusimos "NONE", este método lo capturará
        if (source == null || source.isEmpty() || "NONE".equalsIgnoreCase(source)) {
            return NotificationPreference.none();
        }
        // Por defecto retornamos none() para evitar errores de nulos
        return NotificationPreference.none();
    }
}
