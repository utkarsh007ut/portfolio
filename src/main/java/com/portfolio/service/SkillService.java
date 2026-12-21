package com.portfolio.service;

import com.portfolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    public List<Skill> findAll() {
        return List.of(
                new Skill(1L, "Java"),
                new Skill(2L, "C++"),
                new Skill(3L, "HTML & CSS"),
                new Skill(4L, "JavaScript"),
                new Skill(5L, "SQL"),
                new Skill(6L, "Spring Boot"),
                new Skill(7L, "React (learning)")
        );
    }
}