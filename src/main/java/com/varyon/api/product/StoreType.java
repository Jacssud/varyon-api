package com.varyon.api.product;

import com.fasterxml.jackson.annotation.JsonValue;

public enum StoreType {
    AMAZON("amazon"),
    MERCADO("mercado"),
    ALIEXPRESS("aliexpress");

    private final String value;

    StoreType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
