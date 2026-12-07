
package com.enigma.model;

import java.util.Objects;

public class Clue {

    private final int id;
    private final String name;
    private final String description;
    private final Location location;

    public Clue(int id, String name, String description, Location location) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Clue ID must be positive"
            );
        }

        this.id = id;
        this.name = validate(name, "Clue name");
        this.description = validate(description, "Clue description");
        this.location = Objects.requireNonNull(
                location, "Clue must have a location"
        );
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

    public Location getLocation() {
        return location;
    }
}
