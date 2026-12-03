package com.enigma.service;

import com.enigma.model.Clue;
import com.enigma.model.Detective;
import com.enigma.model.Evidence;
import com.enigma.model.Location;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InvestigationService {

    private final List<Clue> availableClues;

    public InvestigationService() {
        availableClues = new ArrayList<>();
    }

    // Adding a clue to the investigation
    public void addClue(Clue clue) {
        Objects.requireNonNull(clue, "Clue cannot be null");

        Objects.requireNonNull(
                clue.getLocation(),
                "Clue must have a location"
        );

        for (Clue existingClue : availableClues) {
            if (existingClue.getId() == clue.getId()) {
                throw new IllegalArgumentException(
                        "A clue with this ID already exists"
                );
            }
        }

        availableClues.add(clue);
    }

    // Show all clues available at a particular location
    public List<Clue> getCluesAtLocation(Location location) {
        Objects.requireNonNull(location, "Location cannot be null");

        List<Clue> locationClues = new ArrayList<>();

        for (Clue clue : availableClues) {
            if (clue.getLocation().getId().equals(location.getId())) {
                locationClues.add(clue);
            }
        }

        return List.copyOf(locationClues);
    }

    // Creating evidence from a clue
    public Evidence collectEvidence(Clue clue) {
        Objects.requireNonNull(clue, "Clue cannot be null");

        return new Evidence(
                clue.getId(),
                clue.getName(),
                clue.getDescription(),
                clue,
                true
        );
    }

    // Give evidence to the detective
    public void investigateClue(Detective detective, Clue clue) {
        Objects.requireNonNull(detective, "Detective cannot be null");
        Objects.requireNonNull(clue, "Clue cannot be null");

        for (Evidence existingEvidence : detective.getCollectedEvidence()) {
            if (existingEvidence.getId() == clue.getId()) {
                return;
            }
        }

        Evidence evidence = collectEvidence(clue);
        detective.collectEvidence(evidence);
    }

    // Get all available clues
    public List<Clue> getAvailableClues() {
        return List.copyOf(availableClues);
    }
}
