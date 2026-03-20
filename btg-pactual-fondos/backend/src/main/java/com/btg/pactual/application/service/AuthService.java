package com.btg.pactual.application.service;

import com.btg.pactual.application.dto.AuthResponse;
import com.btg.pactual.application.dto.LoginRequest;
import com.btg.pactual.application.dto.RegisterRequest;
import com.btg.pactual.application.dto.UserDTO;
import com.btg.pactual.application.mapper.UserMapper;
import com.btg.pactual.domain.entity.User;
import com.btg.pactual.domain.exception.InvalidCredentialsException;
import com.btg.pactual.domain.exception.UserNotFoundException;
import com.btg.pactual.domain.port.JwtTokenProvider;
import com.btg.pactual.domain.port.PasswordEncoder;
import com.btg.pactual.domain.port.UserRepository;
import com.btg.pactual.domain.valueobject.Money;
import com.btg.pactual.domain.valueobject.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Servicio de autenticación - Casos de uso de login y registro.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserMapper userMapper;

    @Value("${app.business.initial-balance:500000}")
    private long initialBalance;

    /**
     * Registra un nuevo usuario en el sistema.
     */
    public Mono<AuthResponse> register(RegisterRequest request) {
        return userRepository.existsByEmail(request.getEmail())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new IllegalArgumentException("El email ya está registrado"));
                    }

                    String encodedPassword = passwordEncoder.encode(request.getPassword());
                    User newUser = User.create(
                            request.getEmail(),
                            encodedPassword,
                            request.getFullName(),
                            UserRole.CLIENTE,
                            Money.of(initialBalance)
                    );
                    newUser.setPhoneNumber(request.getPhoneNumber());

                    return userRepository.save(newUser)
                            .flatMap(savedUser -> {
                                log.info("Usuario registrado: {}", savedUser.getEmail());
                                return generateAuthResponse(savedUser);
                            });
                });
    }

    /**
     * Autentica un usuario con email y contraseña.
     */
    public Mono<AuthResponse> login(LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .switchIfEmpty(Mono.error(new InvalidCredentialsException()))
                .flatMap(user -> {
                    if (!user.isActive()) {
                        return Mono.error(new IllegalStateException("El usuario está desactivado"));
                    }

                    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                        return Mono.error(new InvalidCredentialsException());
                    }

                    user.recordLogin();
                    return userRepository.save(user)
                            .flatMap(this::generateAuthResponse)
                            .doOnSuccess(response -> log.info("Login exitoso: {}", user.getEmail()));
                });
    }

    /**
     * Obtiene la información del usuario autenticado.
     */
    public Mono<UserDTO> getCurrentUser(String userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new UserNotFoundException(userId)))
                .map(userMapper::toDTO);
    }

    /**
     * Genera una respuesta de autenticación con tokens JWT.
     */
    private Mono<AuthResponse> generateAuthResponse(User user) {
        String accessToken = jwtTokenProvider.generateToken(user.getId(), user.getEmail(), user.getRole());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getId());

        return Mono.just(AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(86400) // 24 horas en segundos
                .user(userMapper.toDTO(user))
                .build());
    }
}
