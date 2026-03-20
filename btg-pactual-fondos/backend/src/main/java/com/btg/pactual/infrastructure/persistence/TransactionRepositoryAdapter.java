package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.Transaction;
import com.btg.pactual.domain.port.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa el puerto TransactionRepository usando MongoDB.
 */
@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepository {

    private final TransactionMongoRepository transactionMongoRepository;

    @Override
    public Mono<Transaction> save(Transaction transaction) {
        return transactionMongoRepository.save(transaction);
    }

    @Override
    public Mono<Transaction> findById(String id) {
        return transactionMongoRepository.findById(id);
    }

    @Override
    public Flux<Transaction> findByUserId(String userId) {
        return transactionMongoRepository.findByUserId(userId);
    }

    @Override
    public Flux<Transaction> findByUserIdAndFundId(String userId, String fundId) {
        return transactionMongoRepository.findByUserIdAndFundId(userId, fundId);
    }

    @Override
    public Mono<Void> delete(String id) {
        return transactionMongoRepository.deleteById(id);
    }
}
