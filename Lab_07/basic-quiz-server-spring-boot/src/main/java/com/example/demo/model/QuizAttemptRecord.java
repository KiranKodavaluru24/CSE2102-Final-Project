package com.example.demo.model;

import com.example.demo.model.questions.QuestionTrueFalse;

public class QuizAttemptRecord {
    private final QuestionTrueFalse question;
    private final Boolean userAnswer;
    private final boolean correct;

    public QuizAttemptRecord(QuestionTrueFalse question, Boolean userAnswer) {
        this.question = question;
        this.userAnswer = userAnswer;
        this.correct = question.checkAnswer(userAnswer);
    }

    public QuestionTrueFalse getQuestion() {
        return question;
    }

    public Boolean getUserAnswer() {
        return userAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }
}
