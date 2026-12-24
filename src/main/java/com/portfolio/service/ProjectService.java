package com.portfolio.service;

import com.portfolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    public List<Project> findAll() {
        return List.of(
                new Project(1L, "Portfolio Website", "A personal developer portfolio built with Spring Boot and Thymeleaf, featuring animated sections, project highlights, and a validated contact form.",
                        "Java, Spring Boot, Thymeleaf, HTML/CSS/JS", "https://portfolio-demo-f6d.pages.dev/", "https://github.com/utkarsh007ut/portfolio"),
                new Project(2L, "Campus Drive Portal", "A campus recruitment portal that helps students discover and apply to placement drives, while giving coordinators a single place to manage drives and applicants.",
                        "Java, Spring Boot", "", "https://github.com/utkarsh007ut/campus-drive-portal")
        );
    }
}