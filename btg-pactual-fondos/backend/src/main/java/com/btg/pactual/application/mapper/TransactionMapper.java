package com.btg.pactual.application.mapper;

import com.btg.pactual.application.dto.TransactionDTO;
import com.btg.pactual.domain.entity.Transaction;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Transaction y TransactionDTO.
 */
@Component
public class TransactionMapper {

    public TransactionDTO toDTO(Transaction transaction) {
        if (transaction == null) {
            return null;
        }

        return TransactionDTO.builder()
                .id(transaction.getId())
                .userId(transaction.getUserId())
                .fundId(transaction.getFundId())
                .fundName(transaction.getFundName())
                .type(transaction.getType().name())
                .amount(transaction.getAmount().getAmount())
                .status(transaction.getStatus())
                .description(transaction.getDescription())
                .createdAt(transaction.getCreatedAt())
                .updatedAt(transaction.getUpdatedAt())
                .build();
    }

    public Transaction toEntity(TransactionDTO dto) {
        if (dto == null) {
            return null;
        }

        return Transaction.builder()
                .id(dto.getId())
                .userId(dto.getUserId())
                .fundId(dto.getFundId())
                .fundName(dto.getFundName())
                .status(dto.getStatus())
                .description(dto.getDescription())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }
}
