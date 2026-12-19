package com.example.demo.model.questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayQuestionsTrueFalse {
    private final List<QuestionTrueFalse> questions = new ArrayList<>();

    public ArrayQuestionsTrueFalse() {
        this("ALL", false);
    }

    public ArrayQuestionsTrueFalse(String category, boolean shuffle) {
        List<QuestionTrueFalse> bank = buildQuestionBank();

        if (category != null && !category.equalsIgnoreCase("ALL") && !category.isBlank()) {
            List<QuestionTrueFalse> filtered = bank.stream()
                    .filter(q -> q.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
            questions.addAll(filtered.isEmpty() ? bank : filtered);
        } else {
            questions.addAll(bank);
        }

        if (shuffle) {
            Collections.shuffle(questions);
        }
    }

    private List<QuestionTrueFalse> buildQuestionBank() {
        List<QuestionTrueFalse> bank = new ArrayList<>();
        bank.add(new QuestionTrueFalse(
                "The Earth is the 3rd planet from its star.",
                true,
                "Astronomy",
                "Mercury and Venus orbit closer to the Sun, making Earth the 3rd planet."));
        bank.add(new QuestionTrueFalse(
                "The Earth and Mars have the same atmosphere.",
                false,
                "Astronomy",
                "Earth's atmosphere is mostly nitrogen and oxygen, while Mars has a thin CO2 atmosphere."));
        bank.add(new QuestionTrueFalse(
                "Saturn is the largest planet in our solar system.",
                false,
                "Astronomy",
                "Jupiter is the largest planet; Saturn is the second largest."));
        bank.add(new QuestionTrueFalse(
                "Jupiter is the largest planet in our solar system.",
                true,
                "Astronomy",
                "Jupiter has more than twice the mass of all other planets combined."));
        bank.add(new QuestionTrueFalse(
                "No planets rotate retrograde in our solar system.",
                false,
                "Astronomy",
                "Venus and Uranus exhibit retrograde axial rotation."));

        bank.add(new QuestionTrueFalse(
                "Thymeleaf templates in Spring Boot are rendered on the server side.",
                true,
                "Software Engineering",
                "Thymeleaf processes HTML templates on the server before sending HTML to the browser."));
        bank.add(new QuestionTrueFalse(
                "In Java, comparing two Boolean objects with '==' always checks value equality.",
                false,
                "Software Engineering",
                "'==' checks reference identity; '.equals()' should be used to compare Boolean values."));
        bank.add(new QuestionTrueFalse(
                "HTTP GET requests should be used to modify server state and submit quiz answers.",
                false,
                "Software Engineering",
                "GET is intended for safe, idempotent retrieval; POST should be used for state-changing submissions."));
        return bank;
    }

    public QuestionTrueFalse getQuestion(int index) {
        if (index < 0 || index >= questions.size()) {
            throw new IndexOutOfBoundsException("Question index out of range: " + index);
        }
        return questions.get(index);
    }

    public QuestionTrueFalse nextQuestion(int i) {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Question list is empty");
        }
        return questions.get(Math.floorMod(i, questions.size()));
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public List<QuestionTrueFalse> getAllQuestions() {
        return Collections.unmodifiableList(questions);
    }
}
