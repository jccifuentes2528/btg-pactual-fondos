package com.btg.pactual.application.service;

import com.btg.pactual.application.dto.LoginRequest;
import com.btg.pactual.application.dto.RegisterRequest;
import com.btg.pactual.application.mapper.UserMapper;
import com.btg.pactual.domain.entity.User;
import com.btg.pactual.domain.exception.InvalidCredentialsException;
import com.btg.pactual.domain.port.JwtTokenProvider;
import com.btg.pactual.domain.port.PasswordEncoder;
import com.btg.pactual.domain.port.UserRepository;
import com.btg.pactual.domain.valueobject.Money;
import com.btg.pactual.domain.valueobject.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para AuthService.
 */
@DisplayName("AuthService Tests")
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @Mock
    private UserMapper userMapper;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(userRepository, passwordEncoder, jwtTokenProvider, userMapper);
    }

    @Test
    @DisplayName("Should register a new user successfully")
    void testRegisterSuccess() {
        RegisterRequest request = new RegisterRequest(
                "newuser@example.com",
                "password123",
                "New User",
                "+573001234567"
        );

        User newUser = User.create(
                request.getEmail(),
                "encoded_password",
                request.getFullName(),
                UserRole.CLIENTE,
                Money.of(500000)
        );

        when(userRepository.existsByEmail(request.getEmail())).thenReturn(Mono.just(false));
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(Mono.just(newUser));
        when(jwtTokenProvider.generateToken(anyString(), anyString(), any(UserRole.class)))
                .thenReturn("access_token");
        when(jwtTokenProvider.generateRefreshToken(anyString()))
                .thenReturn("refresh_token");
        when(userMapper.toDTO(any(User.class))).thenReturn(null);

        StepVerifier.create(authService.register(request))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should fail registration when email already exists")
    void testRegisterEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest(
                "existing@example.com",
                "password123",
                "User",
                "+573001234567"
        );

        when(userRepository.existsByEmail(request.getEmail())).thenReturn(Mono.just(true));

        StepVerifier.create(authService.register(request))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    @DisplayName("Should login successfully with valid credentials")
    void testLoginSuccess() {
        LoginRequest request = new LoginRequest("user@example.com", "password123");

        User user = User.create(
                request.getEmail(),
                "encoded_password",
                "User",
                UserRole.CLIENTE,
                Money.of(500000)
        );

        when(userRepository.findByEmail(request.getEmail())).thenReturn(Mono.just(user));
        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(true);
        when(userRepository.save(any(User.class))).thenReturn(Mono.just(user));
        when(jwtTokenProvider.generateToken(anyString(), anyString(), any(UserRole.class)))
                .thenReturn("access_token");
        when(jwtTokenProvider.generateRefreshToken(anyString()))
                .thenReturn("refresh_token");
        when(userMapper.toDTO(any(User.class))).thenReturn(null);

        StepVerifier.create(authService.login(request))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should fail login with invalid credentials")
    void testLoginInvalidCredentials() {
        LoginRequest request = new LoginRequest("user@example.com", "wrongpassword");

        User user = User.create(
                request.getEmail(),
                "encoded_password",
                "User",
                UserRole.CLIENTE,
                Money.of(500000)
        );

        when(userRepository.findByEmail(request.getEmail())).thenReturn(Mono.just(user));
        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(false);

        StepVerifier.create(authService.login(request))
                .expectError(InvalidCredentialsException.class)
                .verify();
    }
}
