package com.btg.pactual.domain.port;

import com.btg.pactual.domain.entity.User;
import reactor.core.publisher.Mono;

/**
 * Puerto (interfaz) que define las operaciones de persistencia para User.
 * Implementación en capa de infraestructura.
 */
public interface UserRepository {

    Mono<User> save(User user);

    Mono<User> findById(String id);

    Mono<User> findByEmail(String email);

    Mono<Void> delete(String id);

    Mono<Boolean> existsByEmail(String email);
}
