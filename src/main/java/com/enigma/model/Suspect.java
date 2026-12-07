package com.enigma.model;

import java.util.Objects;

public class Suspect extends Person {
    private String motive;
    private String alibi;
    private String relationshipToVictim;
    private int suspicionLevel;
    private final boolean guilty;
    public Suspect(String name, int age, String gender,
                   String motive, String alibi,
                   String relationshipToVictim,
                   int suspicionLevel, boolean guilty) {

        super(name, age, gender);

        this.motive = validate(motive, "Motive");
        this.alibi = validate(alibi, "Alibi");
        this.relationshipToVictim = validate(
                relationshipToVictim, "Relationship to victim"
        );

        setSuspicionLevel(suspicionLevel);
        this.guilty = guilty;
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

    public String getMotive() {
        return motive;
    }

    public String getAlibi() {
        return alibi;
    }

    public String getRelationshipToVictim() {
        return relationshipToVictim;
    }

    public int getSuspicionLevel() {
        return suspicionLevel;
    }

    public boolean isGuilty() {
        return guilty;
    }

    // Setters

    public void setMotive(String motive) {
        this.motive = validate(motive, "Motive");
    }

    public void setAlibi(String alibi) {
        this.alibi = validate(alibi, "Alibi");
    }

    public void setRelationshipToVictim(String relationshipToVictim) {
        this.relationshipToVictim = validate(
                relationshipToVictim, "Relationship to victim"
        );
    }

    public void setSuspicionLevel(int suspicionLevel) {
        if (suspicionLevel < 0) {
            throw new IllegalArgumentException(
                    "Suspicion level cannot be negative"
            );
        }

        this.suspicionLevel = suspicionLevel;
    }

    // Display suspect information
    public void displaySuspectInfo() {
        System.out.println("----- Suspect Information -----");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Motive: " + motive);
        System.out.println("Alibi: " + alibi);
        System.out.println("Relationship to Victim: " + relationshipToVictim);
        System.out.println("Suspicion Level: " + suspicionLevel);
    }
}
