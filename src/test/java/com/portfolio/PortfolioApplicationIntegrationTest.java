package com.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class PortfolioApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Value("${app.profile.name}")
    private String profileName;

    @Test
    void homeRendersPageWithProjectsAndSkills() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("projects"))
                .andExpect(model().attributeExists("skills"))
                .andExpect(model().attributeExists("contactForm"))
                .andExpect(content().string(containsString("Hello, I am")))
                .andExpect(content().string(containsString(profileName)))
                .andExpect(content().string(containsString("Portfolio Website")))
                .andExpect(content().string(containsString("Spring Boot")));
    }

    @Test
    void invalidContactSubmissionReturnsErrors() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "")
                        .param("email", "bad-email")
                        .param("message", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("contactForm", "name", "email", "message"));
    }

    @Test
    void validContactSubmissionRedirectsWithSuccess() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "Test User")
                        .param("email", "test@example.com")
                        .param("message", "Hello there"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("contactSuccess", true));
    }
}
