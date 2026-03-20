package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.Fund;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo de MongoDB para Fund.
 */
@Repository
public interface FundMongoRepository extends ReactiveMongoRepository<Fund, String> {

    Mono<Fund> findByName(String name);

    Flux<Fund> findByCategory(String category);

    Mono<Boolean> existsByName(String name);
}
