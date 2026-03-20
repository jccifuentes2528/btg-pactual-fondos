package com.btg.pactual.domain.exception;

/**
 * Excepción lanzada cuando las credenciales son inválidas.
 */
public class InvalidCredentialsException extends DomainException {

    public InvalidCredentialsException() {
        super("Credenciales inválidas. Por favor, verifique su email y contraseña.");
    }

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
