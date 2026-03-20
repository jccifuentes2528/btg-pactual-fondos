package com.btg.pactual.domain.valueobject;

/**
 * Enumeración de roles de usuario en el sistema.
 */
public enum UserRole {
    CLIENTE("ROLE_CLIENTE", "Cliente de BTG Pactual"),
    ASESOR("ROLE_ASESOR", "Asesor de BTG Pactual"),
    ADMIN("ROLE_ADMIN", "Administrador del sistema");

    private final String authority;
    private final String description;

    UserRole(String authority, String description) {
        this.authority = authority;
        this.description = description;
    }

    public String getAuthority() {
        return authority;
    }

    public String getDescription() {
        return description;
    }

    public static UserRole fromAuthority(String authority) {
        for (UserRole role : UserRole.values()) {
            if (role.authority.equals(authority)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown authority: " + authority);
    }
}
