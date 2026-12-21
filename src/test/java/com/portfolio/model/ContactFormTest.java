package com.portfolio.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContactFormTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private static ContactForm form(String name, String email, String message) {
        ContactForm contactForm = new ContactForm();
        contactForm.setName(name);
        contactForm.setEmail(email);
        contactForm.setMessage(message);
        return contactForm;
    }

    @Test
    void validFormHasNoViolations() {
        assertTrue(validator.validate(form("Alice", "alice@example.com", "Hello")).isEmpty());
    }

    @Test
    void blankFieldsAreRejected() {
        assertEquals(3, validator.validate(form("", "", " ")).size());
    }

    @Test
    void invalidEmailIsRejected() {
        assertEquals(1, validator.validate(form("Alice", "not-an-email", "Hello")).size());
    }
}