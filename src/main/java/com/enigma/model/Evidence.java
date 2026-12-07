
package com.enigma.model;

import java.util.Objects;

public class Evidence {

    private final int id;
    private final String name;
    private final String description;
    private final Clue clue;
    private final boolean important;

    public Evidence(int id, String name, String description,
                    Clue clue, boolean important) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Evidence ID must be positive"
            );
        }

        this.id = id;
        this.name = validate(name, "Evidence name");
        this.description = validate(description, "Evidence description");
        this.clue = Objects.requireNonNull(
                clue, "Evidence must be linked to a clue"
        );
        this.important = important;
    }

    private String validate(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty"
            );
        }

        return value.trim();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Clue getClue() {
        return clue;
    }

    public boolean isImportant() {
        return important;
    }
}
