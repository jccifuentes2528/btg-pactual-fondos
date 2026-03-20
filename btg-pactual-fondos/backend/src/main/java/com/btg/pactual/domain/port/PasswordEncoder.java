package com.btg.pactual.domain.port;

/**
 * Puerto (interfaz) que define las operaciones de encriptación de contraseñas.
 * Implementación en capa de infraestructura.
 */
public interface PasswordEncoder {

    String encode(String rawPassword);

    boolean matches(String rawPassword, String encodedPassword);
}
