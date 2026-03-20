package com.btg.pactual.domain.exception;

/**
 * Excepción lanzada cuando un usuario no tiene saldo suficiente para una transacción.
 */
public class InsufficientBalanceException extends DomainException {

    private final String fundName;

    public InsufficientBalanceException(String fundName) {
        super("No tiene saldo disponible para vincularse al fondo " + fundName);
        this.fundName = fundName;
    }

    public String getFundName() {
        return fundName;
    }
}
