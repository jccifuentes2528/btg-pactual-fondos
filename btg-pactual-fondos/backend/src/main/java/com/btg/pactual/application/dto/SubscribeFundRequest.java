package com.btg.pactual.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para solicitud de suscripción a un fondo.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscribeFundRequest {

    @NotBlank(message = "El ID del fondo es requerido")
    private String fundId;

    private String notificationChannel; // EMAIL, SMS, BOTH, NONE
}
