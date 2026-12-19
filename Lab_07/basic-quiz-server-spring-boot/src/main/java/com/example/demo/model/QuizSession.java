package com.example.demo.model;

import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizSession {
    private final String playerName;
    private final String category;
    private final ArrayQuestionsTrueFalse questionBank;
    private final List<QuizAttemptRecord> history = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;

    public QuizSession() {
        this("Guest", "ALL", false);
    }

    public QuizSession(String playerName, String category, boolean shuffle) {
        this.playerName = (playerName == null || playerName.isBlank()) ? "Guest" : playerName.trim();
        this.category = (category == null || category.isBlank()) ? "ALL" : category;
        this.questionBank = new ArrayQuestionsTrueFalse(this.category, shuffle);
    }

    public boolean isFinished() {
        return currentIndex >= questionBank.getTotalQuestions();
    }

    public QuestionTrueFalse getCurrentQuestion() {
        if (isFinished()) {
            return null;
        }
        return questionBank.getQuestion(currentIndex);
    }

    public QuizAttemptRecord submitAnswer(Boolean userAnswer) {
        if (isFinished()) {
            throw new IllegalStateException("Quiz is already completed.");
        }
        QuestionTrueFalse current = getCurrentQuestion();
        QuizAttemptRecord record = new QuizAttemptRecord(current, userAnswer);
        history.add(record);
        if (record.isCorrect()) {
            score++;
        }
        currentIndex++;
        return record;
    }

    public int getCurrentQuestionNumber() {
        return Math.min(currentIndex + 1, getTotalQuestions());
    }

    public int getTotalQuestions() {
        return questionBank.getTotalQuestions();
    }

    public int getScore() {
        return score;
    }

    public int getPercentage() {
        if (getTotalQuestions() == 0) {
            return 0;
        }
        return (int) Math.round((score * 100.0) / getTotalQuestions());
    }

    public int getProgressPercent() {
        if (getTotalQuestions() == 0) {
            return 0;
        }
        return (int) Math.round((currentIndex * 100.0) / getTotalQuestions());
    }

    public boolean isPassed() {
        return getPercentage() >= 70;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getCategory() {
        return category;
    }

    public List<QuizAttemptRecord> getHistory() {
        return Collections.unmodifiableList(history);
    }
}
