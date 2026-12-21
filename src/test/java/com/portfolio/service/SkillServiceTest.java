package com.portfolio.service;

import com.portfolio.model.Skill;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SkillServiceTest {

    private final SkillService service = new SkillService();

    @Test
    void findAllReturnsKnownSkills() {
        List<Skill> skills = service.findAll();
        List<String> names = skills.stream().map(Skill::getName).toList();

        assertTrue(names.contains("Java"));
        assertTrue(names.contains("JavaScript"));
        assertTrue(names.contains("SQL"));
        assertTrue(names.contains("Spring Boot"));
    }
}