
package com.enigma.service;

import com.enigma.model.Question;
import com.enigma.model.Suspect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

public class InterrogationService {

    private static final int END_INTERVIEW_OPTION = 4;
    private static final int SUSPICION_INCREASE = 10;
    private static final int MAX_SUSPICION = 100;
    private static final String DEAN_NAME = "Dean";

    private final Scanner scanner;
    private final List<Question> questions;
    private final Map<String, Set<Integer>> askedQuestions;

    public InterrogationService(Scanner scanner) {
        this.scanner = Objects.requireNonNull(
                scanner, "Scanner cannot be null"
        );

        questions = List.of(
                new Question(1, "Where were you at 11:47 PM?", "Alibi"),
                new Question(2, "What was your relationship with Evan?", "Relationship"),
                new Question(3, "What do you know about Maya's old case?", "Motive")
        );

        askedQuestions = new HashMap<>();
    }

    public void interrogate(Suspect suspect) {
        Objects.requireNonNull(suspect, "Suspect cannot be null");

        System.out.println("\n===== INTERROGATION =====");
        System.out.println("Suspect: " + suspect.getName());
        System.out.println("Relationship to Evan: "
                + suspect.getRelationshipToVictim());

        Set<Integer> suspectAskedQuestions =
                askedQuestions.computeIfAbsent(
                        suspect.getName(),
                        key -> new HashSet<>()
                );

        boolean interviewing = true;

        while (interviewing) {

            List<Question> unansweredQuestions = new ArrayList<>();

            for (Question question : questions) {
                if (!suspectAskedQuestions.contains(question.getId())) {
                    unansweredQuestions.add(question);
                }
            }

            if (unansweredQuestions.isEmpty()) {
                System.out.println("\nAll questions have been asked.");
                break;
            }

            System.out.println("\nChoose a question:");

            for (Question question : unansweredQuestions) {
                question.displayQuestion();
            }

            System.out.println(END_INTERVIEW_OPTION + ". End the interview");

            int choice = readChoice(suspectAskedQuestions);

            if (choice == END_INTERVIEW_OPTION) {
                interviewing = false;
                continue;
            }

            Question selectedQuestion = getQuestion(choice);

            // Mark the question as asked for this suspect.
            suspectAskedQuestions.add(choice);

            System.out.println("\nDetective: "
                    + selectedQuestion.getQuestionText());

            System.out.println(suspect.getName() + ": "
                    + getAnswer(suspect, choice));

            // Dean's answer about the old case increases suspicion once.
            if (DEAN_NAME.equals(suspect.getName())
                    && choice == 3) {

                suspect.setSuspicionLevel(
                        Math.min(
                                MAX_SUSPICION,
                                suspect.getSuspicionLevel()
                                        + SUSPICION_INCREASE
                        )
                );
            }
        }

        System.out.println("\n===== INTERROGATION COMPLETE =====");
        System.out.println("Current Suspicion Level: "
                + suspect.getSuspicionLevel());
    }

    private Question getQuestion(int id) {
        return questions.stream()
                .filter(question -> question.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid question ID")
                );
    }

    private String getAnswer(Suspect suspect, int choice) {
        String name = suspect.getName();

        if ("Noah".equals(name)) {
            if (choice == 1) return "I was in the cafeteria when the power went out.";
            if (choice == 2) return "Evan was my business partner. We argued about the old case.";
            return "I knew Maya, but I did not want the old case reopened.";
        }

        if ("Nora".equals(name)) {
            if (choice == 1) return "I met Evan earlier, but I left before he disappeared.";
            if (choice == 2) return "Maya was my friend. Evan asked me about her.";
            return "I was afraid people would blame me, so I kept quiet.";
        }

        if (DEAN_NAME.equals(name)) {
            if (choice == 1) return "I was checking the security system.";
            if (choice == 2) return "I was responsible for security at the station.";
            return "I cannot explain why that old security record was changed.";
        }

        if (choice == 1) return "I was in the station lobby.";
        if (choice == 2) return "Maya was my sister. I wanted to protect her.";

        return "Maya warned me not to trust the people who were with her that night.";
    }

    private int readChoice(Set<Integer> askedQuestions) {
        while (true) {
            System.out.print("Question number: ");

            String answer = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(answer);

                if (choice == END_INTERVIEW_OPTION) {
                    return choice;
                }

                if (choice >= 1 && choice <= questions.size()
                        && !askedQuestions.contains(choice)) {
                    return choice;
                }

            } catch (NumberFormatException ignored) {
                // Ask again if the input was not a number.
            }

            System.out.println(
                    "Enter an unanswered question number or "
                            + END_INTERVIEW_OPTION + " to end."
            );
        }
    }

    public void showSuspect(Suspect suspect) {
        Objects.requireNonNull(suspect, "Suspect cannot be null");

        System.out.println("\n----- SUSPECT -----");
        System.out.println("Name: " + suspect.getName());
        System.out.println("Age: " + suspect.getAge());
        System.out.println("Gender: " + suspect.getGender());
        System.out.println("Motive: " + suspect.getMotive());
        System.out.println("Alibi: " + suspect.getAlibi());
        System.out.println("Suspicion Level: "
                + suspect.getSuspicionLevel());
    }
}
