package com.btg.pactual.domain.port;

import com.btg.pactual.domain.entity.Transaction;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto (interfaz) que define las operaciones de persistencia para Transaction.
 * Implementación en capa de infraestructura.
 */
public interface TransactionRepository {

    Mono<Transaction> save(Transaction transaction);

    Mono<Transaction> findById(String id);

    Flux<Transaction> findByUserId(String userId);

    Flux<Transaction> findByUserIdAndFundId(String userId, String fundId);

    Mono<Void> delete(String id);
}
