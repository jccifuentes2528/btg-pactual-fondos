package com.btg.pactual.presentation.controller;

import com.btg.pactual.application.dto.FundDTO;
import lombok.extern.slf4j.Slf4j;
import com.btg.pactual.application.service.FundService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para gestión de fondos.
 */
@RestController
@RequestMapping("/api/v1/funds")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Fondos", description = "Endpoints para gestión de fondos de inversión")
public class FundController {

    private final FundService fundService;

    @GetMapping
    @Operation(summary = "Obtener todos los fondos", description = "Retorna la lista de todos los fondos disponibles")
    public Flux<FundDTO> getAllFunds() {
        log.info("Obteniendo todos los fondos");
        return fundService.getAllFunds();
    }

    @GetMapping("/{fundId}")
    @Operation(summary = "Obtener fondo por ID", description = "Retorna los detalles de un fondo específico")
    public Mono<ResponseEntity<FundDTO>> getFundById(@PathVariable String fundId) {
        log.info("Obteniendo fondo: {}", fundId);
        return fundService.getFundById(fundId)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error obteniendo fondo: {}", error.getMessage());
                    return Mono.error(error);
                });
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Obtener fondos por categoría", description = "Retorna los fondos de una categoría específica (FPV, FIC)")
    public Flux<FundDTO> getFundsByCategory(@PathVariable String category) {
        log.info("Obteniendo fondos por categoría: {}", category);
        return fundService.getFundsByCategory(category);
    }
}
