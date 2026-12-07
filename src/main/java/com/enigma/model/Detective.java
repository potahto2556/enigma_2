
package com.enigma.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Detective extends Person {

    private final List<Evidence> collectedEvidence;
    private int score;

    public Detective(String name, int age, String gender) {
        super(name, age, gender);

        collectedEvidence = new ArrayList<>();
        score = 0;
    }

    // Add evidence to detective's collection
    public void collectEvidence(Evidence evidence) {
        Objects.requireNonNull(evidence, "Evidence cannot be null");

        if (hasCollectedEvidence(evidence.getId())) {
            throw new IllegalArgumentException(
                    "Evidence with this ID has already been collected"
            );
        }

        collectedEvidence.add(evidence);
    }

    // Check whether evidence with a particular ID has been collected
    public boolean hasCollectedEvidence(int evidenceId) {
        return collectedEvidence.stream()
                .anyMatch(evidence -> evidence.getId() == evidenceId);
    }

    // Get all collected evidence
    public List<Evidence> getCollectedEvidence() {
        return List.copyOf(collectedEvidence);
    }

    // Add or deduct points from score
    public void addScore(int points) {
        score = Math.addExact(score, points);
    }

    // Get current score
    public int getScore() {
        return score;
    }

    // Display detective information
    public void displayDetectiveInfo() {
        System.out.println("----- Detective Information -----");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Score: " + score);
        System.out.println("Evidence Collected: " + collectedEvidence.size());
    }
}
