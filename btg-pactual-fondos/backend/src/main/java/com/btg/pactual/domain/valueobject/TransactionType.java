package com.btg.pactual.domain.valueobject;

/**
 * Enumeración de tipos de transacción en el sistema.
 */
public enum TransactionType {
    SUSCRIPCION("Suscripción a fondo", "El cliente se suscribe a un fondo"),
    CANCELACION("Cancelación de suscripción", "El cliente cancela su suscripción a un fondo");

    private final String name;
    private final String description;

    TransactionType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
