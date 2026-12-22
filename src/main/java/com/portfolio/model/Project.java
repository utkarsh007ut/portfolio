package com.portfolio.model;

public class Project {
    private Long id;
    private String title;
    private String description;
    private String tech;
    private String demoUrl;
    private String githubUrl;

    public Project(Long id, String title, String description) {
        this(id, title, description, "", "", "");
    }

    public Project(Long id, String title, String description, String tech, String demoUrl, String githubUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tech = tech;
        this.demoUrl = demoUrl;
        this.githubUrl = githubUrl;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getTech() { return tech; }
    public String getDemoUrl() { return demoUrl; }
    public String getGithubUrl() { return githubUrl; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setTech(String tech) { this.tech = tech; }
    public void setDemoUrl(String demoUrl) { this.demoUrl = demoUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
}
