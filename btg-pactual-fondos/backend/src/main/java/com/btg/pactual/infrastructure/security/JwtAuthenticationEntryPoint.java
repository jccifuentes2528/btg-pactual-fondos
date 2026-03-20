package com.btg.pactual.infrastructure.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * Punto de entrada para errores de autenticación JWT.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationEntryPoint implements ServerAuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> commence(ServerWebExchange exchange, AuthenticationException e) {
        log.error("Responding with unauthorized error. Message: {}", e.getMessage());

        exchange.getResponse().setStatusCode(org.springframework.http.HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> response = new HashMap<>();
        response.put("status", 401);
        response.put("message", "Unauthorized: " + e.getMessage());
        response.put("timestamp", System.currentTimeMillis());

        return exchange.getResponse().writeWith(
                Mono.fromCallable(() -> {
                    byte[] bytes = objectMapper.writeValueAsBytes(response);
                    return exchange.getResponse().bufferFactory().wrap(bytes);
                })
        );
    }
}
