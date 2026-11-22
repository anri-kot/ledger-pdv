package com.ledger.user;

import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {
    ADMIN,
    OPERATOR;

    @Override
    public String getAuthority() {
        return "ROLE_" + name();
    }
}