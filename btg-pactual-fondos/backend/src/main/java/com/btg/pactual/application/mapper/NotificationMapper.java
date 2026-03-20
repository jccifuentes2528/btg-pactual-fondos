package com.btg.pactual.application.mapper;

import com.btg.pactual.application.dto.NotificationDTO;
import com.btg.pactual.domain.entity.Notification;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Notification y NotificationDTO.
 */
@Component
public class NotificationMapper {

    public NotificationDTO toDTO(Notification notification) {
        if (notification == null) {
            return null;
        }

        return NotificationDTO.builder()
                .id(notification.getId())
                .userId(notification.getUserId())
                .transactionId(notification.getTransactionId())
                .fundName(notification.getFundName())
                .channel(notification.getChannel().name())
                .recipient(notification.getRecipient())
                .subject(notification.getSubject())
                .message(notification.getMessage())
                .status(notification.getStatus().name())
                .errorMessage(notification.getErrorMessage())
                .createdAt(notification.getCreatedAt())
                .sentAt(notification.getSentAt())
                .build();
    }

    public Notification toEntity(NotificationDTO dto) {
        if (dto == null) {
            return null;
        }

        return Notification.builder()
                .id(dto.getId())
                .userId(dto.getUserId())
                .transactionId(dto.getTransactionId())
                .fundName(dto.getFundName())
                .recipient(dto.getRecipient())
                .subject(dto.getSubject())
                .message(dto.getMessage())
                .createdAt(dto.getCreatedAt())
                .sentAt(dto.getSentAt())
                .build();
    }
}
