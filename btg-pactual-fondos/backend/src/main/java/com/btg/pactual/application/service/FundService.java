package com.btg.pactual.application.service;

import com.btg.pactual.application.dto.FundDTO;
import com.btg.pactual.application.mapper.FundMapper;
import com.btg.pactual.domain.entity.Fund;
import com.btg.pactual.domain.exception.FundNotFoundException;
import com.btg.pactual.domain.port.FundRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Servicio de fondos - Casos de uso de gestión de fondos.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class FundService {

    private final FundRepository fundRepository;
    private final FundMapper fundMapper;

    /**
     * Obtiene todos los fondos disponibles.
     */
    public Flux<FundDTO> getAllFunds() {
        return fundRepository.findAll()
                .filter(Fund::isActive)
                .map(fundMapper::toDTO)
                .doOnNext(fund -> log.debug("Fondo obtenido: {}", fund.getName()));
    }

    /**
     * Obtiene un fondo por su ID.
     */
    public Mono<FundDTO> getFundById(String fundId) {
        return fundRepository.findById(fundId)
                .switchIfEmpty(Mono.error(new FundNotFoundException(fundId)))
                .map(fundMapper::toDTO);
    }

    /**
     * Obtiene fondos por categoría.
     */
    public Flux<FundDTO> getFundsByCategory(String category) {
        return fundRepository.findByCategory(category)
                .filter(Fund::isActive)
                .map(fundMapper::toDTO)
                .doOnNext(fund -> log.debug("Fondo por categoría: {}", fund.getName()));
    }

    /**
     * Obtiene un fondo por su nombre.
     */
    public Mono<Fund> getFundByName(String name) {
        return fundRepository.findByName(name)
                .switchIfEmpty(Mono.error(new FundNotFoundException(name)));
    }

    /**
     * Crea un nuevo fondo (solo para administradores).
     */
    public Mono<FundDTO> createFund(FundDTO fundDTO) {
        return fundRepository.existsByName(fundDTO.getName())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new IllegalArgumentException("El fondo ya existe"));
                    }

                    Fund fund = fundMapper.toEntity(fundDTO);
                    return fundRepository.save(fund)
                            .map(fundMapper::toDTO)
                            .doOnSuccess(saved -> log.info("Fondo creado: {}", saved.getName()));
                });
    }
}
