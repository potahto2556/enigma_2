
package com.enigma.service;

import com.enigma.model.Detective;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ScoreService {

    private static final int CLUE_POINTS = 10;
    private static final int EVIDENCE_POINTS = 20;
    private static final int INTERROGATION_POINTS = 15;
    private static final int CORRECT_DEDUCTION_BONUS = 50;

    private final Set<String> rewardedAchievements = new HashSet<>();

    // Award points for discovering a clue.
    public void awardCluePoints(Detective detective, int clueId) {
        validateDetective(detective);
        validateAchievementId(clueId);

        if (hasAlreadyReceivedReward(
                detective, "CLUE", clueId)) {
            return;
        }

        detective.addScore(CLUE_POINTS);
        System.out.println("+" + CLUE_POINTS
                + " points for discovering a clue!");
    }

    // Award points for collecting important evidence.
    public void awardEvidencePoints(Detective detective, int evidenceId) {
        validateDetective(detective);
        validateAchievementId(evidenceId);

        if (hasAlreadyReceivedReward(
                detective, "EVIDENCE", evidenceId)) {
            return;
        }

        detective.addScore(EVIDENCE_POINTS);
        System.out.println("+" + EVIDENCE_POINTS
                + " points for collecting evidence!");
    }

    // Award points for successfully completing an interrogation.
    public void awardInterrogationPoints(
            Detective detective, String suspectName) {

        validateDetective(detective);
        Objects.requireNonNull(
                suspectName, "Suspect name cannot be null"
        );

        if (suspectName.isBlank()) {
            throw new IllegalArgumentException(
                    "Suspect name cannot be empty"
            );
        }

        String normalizedName = suspectName.trim();

        if (hasAlreadyReceivedReward(
                detective, "INTERROGATION", normalizedName)) {
            return;
        }

        detective.addScore(INTERROGATION_POINTS);
        System.out.println("+" + INTERROGATION_POINTS
                + " points for completing an interrogation!");
    }

    // Award a bonus for making the correct deduction.
    public void awardCorrectDeduction(Detective detective) {
        validateDetective(detective);

        if (hasAlreadyReceivedReward(
                detective, "CORRECT_DEDUCTION", "FINAL")) {
            return;
        }

        detective.addScore(CORRECT_DEDUCTION_BONUS);
        System.out.println("+" + CORRECT_DEDUCTION_BONUS
                + " points for making the correct deduction!");
    }

    // Deduct points for a wrong deduction.
    public void deductPoints(Detective detective, int points) {
        validateDetective(detective);

        if (points <= 0) {
            throw new IllegalArgumentException(
                    "Deduction points must be positive"
            );
        }

        detective.addScore(-points);
        System.out.println("-" + points + " points!");
    }

    // Check whether an achievement has already been rewarded.
    private boolean hasAlreadyReceivedReward(
            Detective detective, String achievementType,
            Object achievementId) {

        String rewardKey = detective.getName()
                + ":" + achievementType
                + ":" + achievementId;

        return !rewardedAchievements.add(rewardKey);
    }

    // Validate detective input.
    private void validateDetective(Detective detective) {
        Objects.requireNonNull(
                detective, "Detective cannot be null"
        );
    }

    // Validate achievement ID.
    private void validateAchievementId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Achievement ID must be positive"
            );
        }
    }

    // Get the detective's current score.
    public int getScore(Detective detective) {
        validateDetective(detective);
        return detective.getScore();
    }

    // Display the detective's current score.
    public void displayScore(Detective detective) {
        validateDetective(detective);

        System.out.println("\n===== DETECTIVE SCORE =====");
        System.out.println("Detective: " + detective.getName());
        System.out.println("Current Score: " + detective.getScore());
    }
}
