package com.btg.pactual.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para Fund - Transferencia de datos de fondo.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FundDTO {

    private String id;
    private String name;
    private BigDecimal minAmount;
    private String category;
    private String description;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
