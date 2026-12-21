package com.portfolio.controller;

import com.portfolio.model.ContactForm;
import com.portfolio.service.ProjectService;
import com.portfolio.service.SkillService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HomeControllerTest {

    private HomeController controller;

    @BeforeEach
    void setUp() {
        controller = new HomeController(new ProjectService(), new SkillService(), "Your Name", "Write one sentence about what you do here.");
    }

    @Test
    void homeAddsProjectsSkillsProfileAndEmptyFormToModel() {
        ExtendedModelMap model = new ExtendedModelMap();

        String view = controller.home(model);

        assertEquals("index", view);
        assertTrue(model.containsAttribute("projects"));
        assertTrue(model.containsAttribute("skills"));
        assertEquals("Your Name", model.get("profileName"));
        assertEquals("Write one sentence about what you do here.", model.get("profileTagline"));
        assertInstanceOf(ContactForm.class, model.get("contactForm"));
    }

    @Test
    void submitWithErrorsReturnsIndexAndDoesNotFlashSuccess() {
        ContactForm contactForm = new ContactForm();
        BindingResult bindingResult = new BeanPropertyBindingResult(contactForm, "contactForm");
        bindingResult.rejectValue("name", "required", "Name is required");
        ExtendedModelMap model = new ExtendedModelMap();
        RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();

        String view = controller.submitContact(contactForm, bindingResult, model, redirectAttributes);

        assertEquals("index", view);
        assertTrue(model.containsAttribute("projects"));
        assertTrue(model.containsAttribute("skills"));
        assertEquals("Your Name", model.get("profileName"));
        assertTrue(redirectAttributes.getFlashAttributes().isEmpty());
    }

    @Test
    void validSubmitRedirectsAndFlashesSuccess() {
        ContactForm contactForm = new ContactForm();
        contactForm.setName("Alice");
        contactForm.setEmail("alice@example.com");
        contactForm.setMessage("Hello");
        BindingResult bindingResult = new BeanPropertyBindingResult(contactForm, "contactForm");
        ExtendedModelMap model = new ExtendedModelMap();
        RedirectAttributesModelMap redirectAttributes = new RedirectAttributesModelMap();

        String view = controller.submitContact(contactForm, bindingResult, model, redirectAttributes);

        assertEquals("redirect:/", view);
        assertEquals(Boolean.TRUE, redirectAttributes.getFlashAttributes().get("contactSuccess"));
    }
}