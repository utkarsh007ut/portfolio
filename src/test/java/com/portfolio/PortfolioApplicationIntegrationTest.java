package com.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.util.HtmlUtils;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class PortfolioApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Value("${app.profile.name}")
    private String profileName;

    @Value("${app.profile.email}")
    private String profileEmail;

    @Value("${app.profile.phone}")
    private String profilePhone;

    @Value("${app.profile.photo:}")
    private String profilePhoto;

    @Test
    void homeRendersPageWithProjectsSkillsAndContactDetails() throws Exception {
        var result = mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("projects"))
                .andExpect(model().attributeExists("skills"))
                .andExpect(content().string(containsString("Hello, I am")))
                .andExpect(content().string(containsString(profileName)))
                .andExpect(content().string(containsString("Portfolio Website")))
                .andExpect(content().string(containsString("Spring Boot")))
                .andExpect(content().string(containsString("mailto:" + profileEmail)))
                .andExpect(content().string(containsString("tel:" + profilePhone)))
                .andExpect(content().string(containsString(profilePhone)))
                .andExpect(content().string(not(containsString("name=\"message\""))))
                .andReturn();

        String html = result.getResponse().getContentAsString();
        if (profilePhoto == null || profilePhoto.isBlank()) {
            org.junit.jupiter.api.Assertions.assertFalse(html.contains("class=\"hero-photo\""));
        } else {
            org.junit.jupiter.api.Assertions.assertTrue(
                    html.contains("src=\"" + HtmlUtils.htmlEscape(profilePhoto) + "\""));
        }
    }
}
