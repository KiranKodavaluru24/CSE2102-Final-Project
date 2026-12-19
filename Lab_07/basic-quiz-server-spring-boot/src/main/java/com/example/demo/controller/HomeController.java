package com.example.demo.controller;

import com.example.demo.model.Count;
import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.QuizAttemptRecord;
import com.example.demo.model.QuizSession;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    private static final String SESSION_QUIZ = "quizSession";
    private static final String SESSION_PAST_SCORES = "pastScores";

    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        model.addAttribute("pastScores", getPastScores(session));
        return "home";
    }

    @PostMapping("/start-quiz")
    public String startQuiz(
            @RequestParam(defaultValue = "Guest") String playerName,
            @RequestParam(defaultValue = "ALL") String category,
            @RequestParam(defaultValue = "false") boolean shuffle,
            HttpSession session) {
        QuizSession quizSession = new QuizSession(playerName, category, shuffle);
        session.setAttribute(SESSION_QUIZ, quizSession);
        return "redirect:/get_question";
    }

    @GetMapping({"/get_question", "/get-question"})
    public String questionForm(HttpSession session, Model model) {
        QuizSession quizSession = (QuizSession) session.getAttribute(SESSION_QUIZ);
        if (quizSession == null) {
            quizSession = new QuizSession();
            session.setAttribute(SESSION_QUIZ, quizSession);
        }

        if (quizSession.isFinished()) {
            return "redirect:/quiz-result";
        }

        populateQuestionModel(quizSession, model);
        return "question";
    }

    @PostMapping({"/get_question", "/get-question"})
    public String questionFormPOST(
            @RequestParam(required = false) String answer,
            HttpSession session,
            Model model) {
        QuizSession quizSession = (QuizSession) session.getAttribute(SESSION_QUIZ);
        if (quizSession == null) {
            return "redirect:/get_question";
        }

        if (quizSession.isFinished()) {
            return "redirect:/quiz-result";
        }

        if (answer == null || (!answer.equalsIgnoreCase("true") && !answer.equalsIgnoreCase("false"))) {
            model.addAttribute("errorMessage", "Please select True or False before submitting.");
            populateQuestionModel(quizSession, model);
            return "question";
        }

        Boolean answerBool = Boolean.valueOf(answer);
        QuizAttemptRecord lastResult = quizSession.submitAnswer(answerBool);

        if (quizSession.isFinished()) {
            List<String> pastScores = getPastScores(session);
            pastScores.add(String.format("%s (%s): %d/%d (%d%%)",
                    quizSession.getPlayerName(),
                    quizSession.getCategory(),
                    quizSession.getScore(),
                    quizSession.getTotalQuestions(),
                    quizSession.getPercentage()));
            session.setAttribute(SESSION_PAST_SCORES, pastScores);
            return "redirect:/quiz-result";
        }

        model.addAttribute("lastResult", lastResult);
        populateQuestionModel(quizSession, model);
        return "question";
    }

    @GetMapping("/quiz-result")
    public String quizResult(HttpSession session, Model model) {
        QuizSession quizSession = (QuizSession) session.getAttribute(SESSION_QUIZ);
        if (quizSession == null) {
            return "redirect:/";
        }
        model.addAttribute("quiz", quizSession);
        model.addAttribute("pastScores", getPastScores(session));
        return "quiz-result";
    }

    @GetMapping("/reset-quiz")
    public String resetQuiz(HttpSession session) {
        session.removeAttribute(SESSION_QUIZ);
        return "redirect:/";
    }

    @GetMapping("/greeting")
    public String greetingForm(Model model) {
        Count count = new Count();
        count.count = count.count + 1;
        model.addAttribute("greeting", new Greeting());
        model.addAttribute("count", count);
        return "greeting";
    }

    @PostMapping("/greeting")
    public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
        model.addAttribute("greeting", greeting);
        model.addAttribute("count", count);
        return "result";
    }

    private void populateQuestionModel(QuizSession quizSession, Model model) {
        Count count = new Count();
        count.count = quizSession.getCurrentQuestionNumber();

        MyString myString = new MyString();
        myString.setMyString(quizSession.getCurrentQuestion().getQuestion());

        model.addAttribute("quiz", quizSession);
        model.addAttribute("count", count);
        model.addAttribute("myString", myString);
    }

    @SuppressWarnings("unchecked")
    private List<String> getPastScores(HttpSession session) {
        List<String> scores = (List<String>) session.getAttribute(SESSION_PAST_SCORES);
        if (scores == null) {
            scores = new ArrayList<>();
            session.setAttribute(SESSION_PAST_SCORES, scores);
        }
        return scores;
    }
}
