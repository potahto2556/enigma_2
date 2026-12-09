
package com.enigma.service;

import com.enigma.model.Suspect;

import java.util.List;
import java.util.Objects;

public class DeductionService {

    private static final int HIGH_SUSPICION_THRESHOLD = 80;
    private static final int MODERATE_SUSPICION_THRESHOLD = 50;

    // Find the most suspicious suspect
    public Suspect findMostSuspicious(List<Suspect> suspects) {
        validateSuspects(suspects);

        if (suspects.isEmpty()) {
            return null;
        }

        Suspect mostSuspicious = null;

        for (Suspect suspect : suspects) {
            if (mostSuspicious == null
                    || suspect.getSuspicionLevel()
                    > mostSuspicious.getSuspicionLevel()) {
                mostSuspicious = suspect;
            }
        }

        return mostSuspicious;
    }

    // Display deduction about all suspects
    public void displayDeduction(List<Suspect> suspects) {
        validateSuspects(suspects);

        System.out.println("\n===== DEDUCTION =====");

        if (suspects.isEmpty()) {
            System.out.println("No suspects available.");
            return;
        }

        Suspect mostSuspicious = null;

        for (Suspect suspect : suspects) {
            System.out.println(
                    suspect.getName()
                            + " -> Suspicion Level: "
                            + suspect.getSuspicionLevel()
            );

            System.out.println(getDeductionMessage(suspect));

            if (mostSuspicious == null
                    || suspect.getSuspicionLevel()
                    > mostSuspicious.getSuspicionLevel()) {
                mostSuspicious = suspect;
            }
        }

        System.out.println(
                "\nMost Suspicious Person: "
                        + mostSuspicious.getName()
        );

        System.out.println(
                "Suspicion Level: "
                        + mostSuspicious.getSuspicionLevel()
        );
    }

    // Check whether the selected suspect is the culprit
    public boolean checkCulprit(Suspect suspect) {
        Objects.requireNonNull(suspect, "Suspect cannot be null");
        return suspect.isGuilty();
    }

    // Give a deduction message
    public String getDeductionMessage(Suspect suspect) {
        Objects.requireNonNull(suspect, "Suspect cannot be null");

        if (suspect.getSuspicionLevel() >= HIGH_SUSPICION_THRESHOLD) {
            return suspect.getName()
                    + " is highly suspicious. Investigate further!";
        }

        if (suspect.getSuspicionLevel() >= MODERATE_SUSPICION_THRESHOLD) {
            return suspect.getName()
                    + " is moderately suspicious.";
        }

        return suspect.getName()
                + " currently has a low suspicion level.";
    }

    // Validate the suspect list and its elements
    private void validateSuspects(List<Suspect> suspects) {
        Objects.requireNonNull(suspects, "Suspect list cannot be null");
        for (Suspect suspect : suspects) {
            Objects.requireNonNull(
                    suspect,
                    "Suspect list cannot contain null elements"
            );
        }
    }
}
