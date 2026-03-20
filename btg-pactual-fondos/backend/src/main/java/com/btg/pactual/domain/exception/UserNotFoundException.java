package com.btg.pactual.domain.exception;

/**
 * Excepción lanzada cuando un usuario no es encontrado.
 */
public class UserNotFoundException extends DomainException {

    private final String userId;

    public UserNotFoundException(String userId) {
        super("Usuario no encontrado: " + userId);
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }
}
