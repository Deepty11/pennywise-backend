package com.rehnuma.backend.pennywise.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Currency {
    BDT,
    USD;

    @JsonCreator
    public static Currency fromString(String value) {
        if (value == null ||value.isBlank()) { return null; }

        try {
            return Currency.valueOf(value.trim().toUpperCase());
        } catch(IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
