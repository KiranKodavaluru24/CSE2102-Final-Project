package com.example.demo.model.questions;

public class QuestionTrueFalse {
    private String question;
    private Boolean answer;
    private String category;
    private String explanation;

    public QuestionTrueFalse(String question, Boolean answer) {
        this(question, answer, "General", "");
    }

    public QuestionTrueFalse(String question, Boolean answer, String category, String explanation) {
        this.question = question;
        this.answer = answer;
        this.category = category;
        this.explanation = explanation;
    }

    public boolean checkAnswer(Boolean userAnswer) {
        if (userAnswer == null || this.answer == null) {
            return false;
        }
        return this.answer.equals(userAnswer);
    }

    public void setQuestion(String q) {
        this.question = q;
    }

    public String getQuestion() {
        return question;
    }

    public void setAnswer(Boolean a) {
        this.answer = a;
    }

    public Boolean getAnswer() {
        return answer;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
