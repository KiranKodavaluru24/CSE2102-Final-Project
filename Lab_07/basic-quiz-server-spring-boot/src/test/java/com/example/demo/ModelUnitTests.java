package com.example.demo;

import com.example.demo.model.QuizAttemptRecord;
import com.example.demo.model.QuizSession;
import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelUnitTests {

    @Test
    void testQuestionTrueFalseGettersSettersAndCheckAnswer() {
        QuestionTrueFalse q = new QuestionTrueFalse("Java is compiled to bytecode.", true, "CS", "Runs on JVM.");
        assertEquals("Java is compiled to bytecode.", q.getQuestion());
        assertTrue(q.getAnswer());
        assertEquals("CS", q.getCategory());
        assertEquals("Runs on JVM.", q.getExplanation());

        assertTrue(q.checkAnswer(true));
        assertFalse(q.checkAnswer(false));
        assertFalse(q.checkAnswer(null));

        q.setQuestion("Updated question");
        q.setAnswer(false);
        assertEquals("Updated question", q.getQuestion());
        assertFalse(q.getAnswer());
        assertTrue(q.checkAnswer(false));
    }

    @Test
    void testArrayQuestionsNoDuplicateLeakAndCategoryFiltering() {
        ArrayQuestionsTrueFalse firstInstance = new ArrayQuestionsTrueFalse("ALL", false);
        ArrayQuestionsTrueFalse secondInstance = new ArrayQuestionsTrueFalse("ALL", false);

        assertEquals(8, firstInstance.getTotalQuestions());
        assertEquals(firstInstance.getTotalQuestions(), secondInstance.getTotalQuestions());

        ArrayQuestionsTrueFalse astronomyOnly = new ArrayQuestionsTrueFalse("Astronomy", false);
        assertEquals(5, astronomyOnly.getTotalQuestions());
        assertTrue(astronomyOnly.getAllQuestions().stream()
                .allMatch(q -> q.getCategory().equals("Astronomy")));

        assertThrows(IndexOutOfBoundsException.class, () -> astronomyOnly.getQuestion(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> astronomyOnly.getQuestion(5));
    }

    @Test
    void testQuizSessionScoringProgressionAndCompletion() {
        QuizSession session = new QuizSession("Kiran", "Software Engineering", false);
        assertEquals("Kiran", session.getPlayerName());
        assertEquals(3, session.getTotalQuestions());
        assertEquals(1, session.getCurrentQuestionNumber());
        assertFalse(session.isFinished());

        QuizAttemptRecord r1 = session.submitAnswer(true);
        assertTrue(r1.isCorrect());
        assertEquals(1, session.getScore());

        QuizAttemptRecord r2 = session.submitAnswer(true);
        assertFalse(r2.isCorrect());
        assertEquals(1, session.getScore());

        QuizAttemptRecord r3 = session.submitAnswer(false);
        assertTrue(r3.isCorrect());
        assertEquals(2, session.getScore());

        assertTrue(session.isFinished());
        assertNull(session.getCurrentQuestion());
        assertEquals(67, session.getPercentage());
        assertFalse(session.isPassed());
        assertEquals(3, session.getHistory().size());

        assertThrows(IllegalStateException.class, () -> session.submitAnswer(true));
    }
}
