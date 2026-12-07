
package com.enigma.model;

import java.util.Objects;

public class Question {

    private final int id;
    private final String questionText;
    private final String category;

    public Question(int id, String questionText, String category) {
        if (id <= 0) {
            throw new IllegalArgumentException("Question ID must be positive");
        }

        this.id = id;
        this.questionText = validate(questionText, "Question text");
        this.category = validate(category, "Question category");
    }

    private String validate(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }

        return value.trim();
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getCategory() {
        return category;
    }

    public void displayQuestion() {
        System.out.println(id + ". " + questionText);
    }
}
