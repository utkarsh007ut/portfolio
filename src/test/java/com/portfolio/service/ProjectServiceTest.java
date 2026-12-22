package com.portfolio.service;

import com.portfolio.model.Project;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProjectServiceTest {

    private final ProjectService service = new ProjectService();

    @Test
    void findAllReturnsProjects() {
        List<Project> projects = service.findAll();

        assertEquals(2, projects.size());
    }

    @Test
    void findAllContainsExpectedTitles() {
        List<String> titles = service.findAll().stream()
                .map(Project::getTitle)
                .toList();

        assertTrue(titles.contains("Portfolio Website"));
        assertTrue(titles.contains("Campus Drive Portal"));
    }
}