package com.portfolio.service;

import com.portfolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    public List<Project> findAll() {
        return List.of(
                new Project(1L, "Portfolio Website", "A personal portfolio showcasing my skills."),
                new Project(2L, "Task Manager", "A simple task tracking application."),
                new Project(3L, "Blog Engine", "A lightweight blog platform.")
        );
    }
}