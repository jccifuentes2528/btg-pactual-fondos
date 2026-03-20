package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.Transaction;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Repositorio reactivo de MongoDB para Transaction.
 */
@Repository
public interface TransactionMongoRepository extends ReactiveMongoRepository<Transaction, String> {

    Flux<Transaction> findByUserId(String userId);

    Flux<Transaction> findByUserIdAndFundId(String userId, String fundId);
}
