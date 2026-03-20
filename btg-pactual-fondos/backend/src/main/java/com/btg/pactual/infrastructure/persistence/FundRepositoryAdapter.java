package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.Fund;
import com.btg.pactual.domain.port.FundRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa el puerto FundRepository usando MongoDB.
 */
@Component
@RequiredArgsConstructor
public class FundRepositoryAdapter implements FundRepository {

    private final FundMongoRepository fundMongoRepository;

    @Override
    public Mono<Fund> save(Fund fund) {
        return fundMongoRepository.save(fund);
    }

    @Override
    public Mono<Fund> findById(String id) {
        return fundMongoRepository.findById(id);
    }

    @Override
    public Mono<Fund> findByName(String name) {
        return fundMongoRepository.findByName(name);
    }

    @Override
    public Mono<Void> delete(String id) {
        return fundMongoRepository.deleteById(id);
    }

    @Override
    public Flux<Fund> findAll() {
        return fundMongoRepository.findAll();
    }

    @Override
    public Flux<Fund> findByCategory(String category) {
        return fundMongoRepository.findByCategory(category);
    }

    @Override
    public Mono<Boolean> existsByName(String name) {
        return fundMongoRepository.existsByName(name);
    }
}
