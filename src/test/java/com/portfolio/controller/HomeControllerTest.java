package com.portfolio.controller;

import com.portfolio.service.ProjectService;
import com.portfolio.service.SkillService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HomeControllerTest {

    private HomeController controller;

    @BeforeEach
    void setUp() {
        controller = new HomeController(new ProjectService(), new SkillService(),
                "Your Name", "Write one sentence about what you do here.", "About me.", "More about me.",
                "you@example.com", "9267961650", "https://github.com/you", "https://linkedin.com/in/you", "/resume.pdf",
                "/images/profile.jpg");
    }

    @Test
    void homeAddsProjectsSkillsProfileToModel() {
        ExtendedModelMap model = new ExtendedModelMap();

        String view = controller.home(model);

        assertEquals("index", view);
        assertTrue(model.containsAttribute("projects"));
        assertTrue(model.containsAttribute("skills"));
        assertEquals("Your Name", model.get("profileName"));
        assertEquals("Write one sentence about what you do here.", model.get("profileTagline"));
        assertEquals("About me.", model.get("profileAbout"));
        assertEquals("More about me.", model.get("profileAboutDetail"));
        assertEquals("you@example.com", model.get("profileEmail"));
        assertEquals("9267961650", model.get("profilePhone"));
        assertEquals("https://github.com/you", model.get("profileGithub"));
        assertEquals("https://linkedin.com/in/you", model.get("profileLinkedin"));
        assertEquals("/resume.pdf", model.get("profileResumeUrl"));
        assertEquals("/images/profile.jpg", model.get("profilePhoto"));
    }
}