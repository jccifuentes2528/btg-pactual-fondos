package com.btg.pactual.infrastructure.persistence;

import com.btg.pactual.domain.entity.User;
import com.btg.pactual.domain.port.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa el puerto UserRepository usando MongoDB.
 */
@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    private final UserMongoRepository userMongoRepository;

    @Override
    public Mono<User> save(User user) {
        return userMongoRepository.save(user);
    }

    @Override
    public Mono<User> findById(String id) {
        return userMongoRepository.findById(id);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return userMongoRepository.findByEmail(email);
    }

    @Override
    public Mono<Void> delete(String id) {
        return userMongoRepository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return userMongoRepository.existsByEmail(email);
    }
}
