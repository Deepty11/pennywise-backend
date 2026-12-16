package com.rehnuma.backend.pennywise.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Role {
    ROLE_USER,
    ROLE_ADMIN;

    @JsonCreator
    public static Role fromString(String value) {
        if (value == null ||value.isBlank()) { return null; }

        try {
            return Role.valueOf(value.trim().toUpperCase());
        } catch(IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
