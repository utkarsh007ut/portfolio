package com.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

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
                .andExpect(model().attributeExists("projects", "skills", "contactForm", "profileName", "profileTagline"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Featured Projects")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Skills")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hello, I am " + profileName)));
    }

    @Test
    void invalidContactShowsFieldErrors() throws Exception {
        mockMvc.perform(post("/contact"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("contactForm", "name"))
                .andExpect(model().attributeHasFieldErrors("contactForm", "email"))
                .andExpect(model().attributeHasFieldErrors("contactForm", "message"));
    }

    @Test
    void validContactRedirectsWithFlashMessage() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "Alice")
                        .param("email", "alice@example.com")
                        .param("message", "Hello"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("contactSuccess", true));
    }
}