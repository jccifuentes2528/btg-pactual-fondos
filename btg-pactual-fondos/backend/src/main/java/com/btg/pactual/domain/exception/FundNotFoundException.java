package com.btg.pactual.domain.exception;

/**
 * Excepción lanzada cuando un fondo no es encontrado.
 */
public class FundNotFoundException extends DomainException {

    private final String fundId;

    public FundNotFoundException(String fundId) {
        super("Fondo no encontrado: " + fundId);
        this.fundId = fundId;
    }

    public String getFundId() {
        return fundId;
    }
}
