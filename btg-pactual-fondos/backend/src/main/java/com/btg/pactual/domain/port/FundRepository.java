package com.btg.pactual.domain.port;

import com.btg.pactual.domain.entity.Fund;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto (interfaz) que define las operaciones de persistencia para Fund.
 * Implementación en capa de infraestructura.
 */
public interface FundRepository {

    Mono<Fund> save(Fund fund);

    Mono<Fund> findById(String id);

    Mono<Fund> findByName(String name);

    Mono<Void> delete(String id);

    Flux<Fund> findAll();

    Flux<Fund> findByCategory(String category);

    Mono<Boolean> existsByName(String name);
}
