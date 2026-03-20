package com.btg.pactual.application.mapper;

import com.btg.pactual.application.dto.FundDTO;
import com.btg.pactual.domain.entity.Fund;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Fund y FundDTO.
 */
@Component
public class FundMapper {

    public FundDTO toDTO(Fund fund) {
        if (fund == null) {
            return null;
        }

        return FundDTO.builder()
                .id(fund.getId())
                .name(fund.getName())
                .minAmount(fund.getMinAmount().getAmount())
                .category(fund.getCategory())
                .description(fund.getDescription())
                .active(fund.isActive())
                .createdAt(fund.getCreatedAt())
                .updatedAt(fund.getUpdatedAt())
                .build();
    }

    public Fund toEntity(FundDTO dto) {
        if (dto == null) {
            return null;
        }

        return Fund.builder()
                .id(dto.getId())
                .name(dto.getName())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .active(dto.isActive())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }
}
