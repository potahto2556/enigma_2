
package com.enigma.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Case {

    private final String caseId;
    private final String title;
    private final String description;

    private final List<Suspect> suspects;
    private final List<Victim> victims;
    private final List<Clue> clues;
    private final List<Location> locations;

    public Case(String caseId, String title, String description) {
        this.caseId = validate(caseId, "Case ID");
        this.title = validate(title, "Case title");
        this.description = validate(description, "Case description");

        suspects = new ArrayList<>();
        victims = new ArrayList<>();
        clues = new ArrayList<>();
        locations = new ArrayList<>();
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

    public String getCaseId() {
        return caseId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<Suspect> getSuspects() {
        return List.copyOf(suspects);
    }

    public List<Victim> getVictims() {
        return List.copyOf(victims);
    }

    public List<Clue> getClues() {
        return List.copyOf(clues);
    }

    public List<Location> getLocations() {
        return List.copyOf(locations);
    }

    public void addSuspect(Suspect suspect) {
        addUnique(suspects, suspect, "Suspect");
    }

    public void addVictim(Victim victim) {
        addUnique(victims, victim, "Victim");
    }

    public void addClue(Clue clue) {
        addUnique(clues, clue, "Clue");
    }

    public void addLocation(Location location) {
        addUnique(locations, location, "Location");
    }

    private <T> void addUnique(List<T> collection, T item,
                               String itemName) {
        Objects.requireNonNull(item, itemName + " cannot be null");

        if (collection.contains(item)) {
            throw new IllegalArgumentException(
                    itemName + " has already been added to this case"
            );
        }

        collection.add(item);
    }
}
