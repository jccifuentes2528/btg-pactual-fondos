package com.btg.pactual.domain.port;

import com.btg.pactual.domain.valueobject.UserRole;

/**
 * Puerto (interfaz) que define las operaciones de generación y validación de JWT.
 * Implementación en capa de infraestructura.
 */
public interface JwtTokenProvider {

    String generateToken(String userId, String email, UserRole role);

    String generateRefreshToken(String userId);

    String extractUserId(String token);

    String extractEmail(String token);

    UserRole extractRole(String token);

    boolean validateToken(String token);

    boolean isTokenExpired(String token);
}
