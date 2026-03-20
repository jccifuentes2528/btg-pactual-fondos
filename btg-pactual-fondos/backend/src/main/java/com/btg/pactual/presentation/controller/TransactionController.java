package com.btg.pactual.presentation.controller;

import com.btg.pactual.application.dto.SubscribeFundRequest;
import com.btg.pactual.application.dto.TransactionDTO;
import com.btg.pactual.application.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para gestión de transacciones.
 */
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Transacciones", description = "Endpoints para suscripción, cancelación e historial de transacciones")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/subscribe")
    @Operation(summary = "Suscribirse a un fondo", description = "Permite a un usuario suscribirse a un fondo de inversión")
    public Mono<ResponseEntity<TransactionDTO>> subscribeFund(
            Authentication authentication,
            @Valid @RequestBody SubscribeFundRequest request) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
        }

        String userId = authentication.getPrincipal().toString();
        log.info("Suscripción a fondo: usuario={}, fondo={}", userId, request.getFundId());

        return transactionService.subscribeFund(userId, request)
                .map(transaction -> ResponseEntity.status(HttpStatus.CREATED).body(transaction))
                .onErrorResume(error -> {
                    log.error("Error en suscripción: {}", error.getMessage());
                    return Mono.error(error);
                });
    }

    @DeleteMapping("/{fundId}")
    @Operation(summary = "Cancelar suscripción a un fondo", description = "Permite a un usuario cancelar su suscripción a un fondo")
    public Mono<ResponseEntity<TransactionDTO>> cancelSubscription(
            Authentication authentication,
            @PathVariable String fundId) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
        }

        String userId = authentication.getPrincipal().toString();
        log.info("Cancelación de suscripción: usuario={}, fondo={}", userId, fundId);

        return transactionService.cancelSubscription(userId, fundId)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error en cancelación: {}", error.getMessage());
                    return Mono.error(error);
                });
    }

    @GetMapping("/history")
    @Operation(summary = "Obtener historial de transacciones", description = "Retorna todas las transacciones del usuario autenticado")
    public Flux<TransactionDTO> getTransactionHistory(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return Flux.empty();
        }

        String userId = authentication.getPrincipal().toString();
        log.info("Obteniendo historial de transacciones: usuario={}", userId);
        return transactionService.getTransactionHistory(userId);
    }

    @GetMapping("/{transactionId}")
    @Operation(summary = "Obtener transacción por ID", description = "Retorna los detalles de una transacción específica")
    public Mono<ResponseEntity<TransactionDTO>> getTransactionById(@PathVariable String transactionId) {
        log.info("Obteniendo transacción: {}", transactionId);
        return transactionService.getTransactionById(transactionId)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error obteniendo transacción: {}", error.getMessage());
                    return Mono.error(error);
                });
    }
}
