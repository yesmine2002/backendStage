package com.example.stage.entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Type {
    sortie,
    entre;

    @JsonCreator
    public static Type fromString(String value) {
        if (value == null) return null;
        switch (value.toLowerCase()) {
            case "entree":
            case "entre":
                return entre;
            case "sortie":
                return sortie;
            default:
                throw new IllegalArgumentException("Invalid type: " + value);
        }
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
