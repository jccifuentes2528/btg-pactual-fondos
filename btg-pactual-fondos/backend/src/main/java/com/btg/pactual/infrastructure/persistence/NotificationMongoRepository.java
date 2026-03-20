package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.Notification;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Repositorio reactivo de MongoDB para Notification.
 */
@Repository
public interface NotificationMongoRepository extends ReactiveMongoRepository<Notification, String> {

    Flux<Notification> findByUserId(String userId);

    Flux<Notification> findByTransactionId(String transactionId);
}
