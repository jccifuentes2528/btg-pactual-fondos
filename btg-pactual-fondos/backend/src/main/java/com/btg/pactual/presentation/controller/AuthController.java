package com.btg.pactual.presentation.controller;

import com.btg.pactual.application.dto.AuthResponse;
import lombok.extern.slf4j.Slf4j;
import com.btg.pactual.application.dto.LoginRequest;
import com.btg.pactual.application.dto.RegisterRequest;
import com.btg.pactual.application.dto.UserDTO;
import com.btg.pactual.application.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para autenticación.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Autenticación", description = "Endpoints para registro, login y gestión de sesión")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Registrar nuevo usuario", description = "Crea una nueva cuenta de usuario con saldo inicial de COP $500.000")
    public Mono<ResponseEntity<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Registro de nuevo usuario: {}", request.getEmail());
        return authService.register(request)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response))
                .onErrorResume(error -> {
                    log.error("Error en registro: {}", error.getMessage());
                    return Mono.error(error);
                });
    }

    @PostMapping("/login")
    @Operation(summary = "Login de usuario", description = "Autentica un usuario y retorna tokens JWT")
    public Mono<ResponseEntity<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login de usuario: {}", request.getEmail());
        return authService.login(request)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error en login: {}", error.getMessage());
                    return Mono.error(error);
                });
    }

    @GetMapping("/me")
    @Operation(summary = "Obtener usuario actual", description = "Retorna la información del usuario autenticado")
    public Mono<ResponseEntity<UserDTO>> getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
        }

        String userId = authentication.getPrincipal().toString();
        log.info("Obteniendo usuario actual: {}", userId);
        return authService.getCurrentUser(userId)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> {
                    log.error("Error obteniendo usuario: {}", error.getMessage());
                    return Mono.error(error);
                });
    }
}
