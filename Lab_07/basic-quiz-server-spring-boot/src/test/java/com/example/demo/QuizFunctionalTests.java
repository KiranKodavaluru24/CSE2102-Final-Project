package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class QuizFunctionalTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHomePageLoads() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(content().string(containsString("True / False Knowledge Quiz")));
    }

    @Test
    void testFullQuizWorkflowFromStartToFinish() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/start-quiz")
                        .session(session)
                        .param("playerName", "Alex")
                        .param("category", "Software Engineering")
                        .param("shuffle", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/get_question"));

        mockMvc.perform(get("/get_question").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("question"))
                .andExpect(content().string(containsString("Thymeleaf templates in Spring Boot")));

        mockMvc.perform(post("/get_question").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("question"))
                .andExpect(content().string(containsString("Please select True or False")));

        mockMvc.perform(post("/get_question").session(session).param("answer", "true"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Correct!")));

        mockMvc.perform(post("/get_question").session(session).param("answer", "false"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Correct!")));

        mockMvc.perform(post("/get_question").session(session).param("answer", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/quiz-result"));

        mockMvc.perform(get("/quiz-result").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("quiz-result"))
                .andExpect(content().string(containsString("3 / 3")))
                .andExpect(content().string(containsString("100%")));
    }
}
