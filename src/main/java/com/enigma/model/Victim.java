package com.enigma.model;

import java.util.Objects;

public class Victim extends Person {

    private String causeOfDeath;
    private String occupation;
    private String lastSeenLocation;
    private String relationshipToSuspects;

    public Victim(String name, int age, String gender,
                  String causeOfDeath,
                  String occupation,
                  String lastSeenLocation,
                  String relationshipToSuspects) {

        super(name, age, gender);

        this.causeOfDeath = validate(causeOfDeath, "Cause of death");
        this.occupation = validate(occupation, "Occupation");
        this.lastSeenLocation = validate(
                lastSeenLocation, "Last seen location"
        );
        this.relationshipToSuspects = validate(
                relationshipToSuspects, "Relationship to suspects"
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

    // Getters
    public String getCauseOfDeath() {
        return causeOfDeath;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getLastSeenLocation() {
        return lastSeenLocation;
    }

    public String getRelationshipToSuspects() {
        return relationshipToSuspects;
    }

    // Setters
    public void setCauseOfDeath(String causeOfDeath) {
        this.causeOfDeath = validate(causeOfDeath, "Cause of death");
    }

    public void setOccupation(String occupation) {
        this.occupation = validate(occupation, "Occupation");
    }

    public void setLastSeenLocation(String lastSeenLocation) {
        this.lastSeenLocation = validate(
                lastSeenLocation, "Last seen location"
        );
    }

    public void setRelationshipToSuspects(String relationshipToSuspects) {
        this.relationshipToSuspects = validate(
                relationshipToSuspects, "Relationship to suspects"
        );
    }

    // Display victim information
    public void displayVictimInfo() {
        System.out.println("----- Victim Information -----");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Cause of Death: " + causeOfDeath);
        System.out.println("Occupation: " + occupation);
        System.out.println("Last Seen Location: " + lastSeenLocation);
        System.out.println("Relationship to Suspects: " + relationshipToSuspects);
    }
}
