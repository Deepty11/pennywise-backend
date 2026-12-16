package com.rehnuma.backend.pennywise.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AccountType {
    CASH,
    CREDIT_CARD,
    DEBIT_CARD,
    CHECK;

    @JsonCreator
    public static AccountType fromString(String value) {
        if (value == null ||value.isBlank()) { return null; }

        try {
            return AccountType.valueOf(value.trim().toUpperCase());
        } catch(IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
