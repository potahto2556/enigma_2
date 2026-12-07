package com.enigma.model;

import java.util.Objects;

public class Statement {
    private String speaker;
    private String statementText;
    private boolean suspicious;
    private int importanceLevel;

    public Statement(String speaker, String statementText,
                     boolean suspicious, int importanceLevel) {

        this.speaker = validate(speaker, "Speaker");
        this.statementText = validate(statementText, "Statement text");
        this.suspicious = suspicious;
        setImportanceLevel(importanceLevel);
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
    public String getSpeaker() {
        return speaker;
    }

    public String getStatementText() {
        return statementText;
    }

    public boolean isSuspicious() {
        return suspicious;
    }

    public int getImportanceLevel() {
        return importanceLevel;
    }

    // Setters
    public void setSpeaker(String speaker) {
        this.speaker = validate(speaker, "Speaker");
    }

    public void setStatementText(String statementText) {
        this.statementText = validate(statementText, "Statement text");
    }

    public void setSuspicious(boolean suspicious) {
        this.suspicious = suspicious;
    }

    public void setImportanceLevel(int importanceLevel) {
        if (importanceLevel < 0) {
            throw new IllegalArgumentException(
                    "Importance level cannot be negative"
            );
        }
        this.importanceLevel = importanceLevel;
    }

    // Display statement
    public void displayStatement() {
        System.out.println("===== STATEMENT =====");
        System.out.println("Speaker: " + speaker);
        System.out.println("Statement: " + statementText);
        System.out.println("Suspicious: " + suspicious);
        System.out.println("Importance Level: " + importanceLevel);
    }
}
