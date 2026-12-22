package com.portfolio.controller;

import com.portfolio.service.ProjectService;
import com.portfolio.service.SkillService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProjectService projectService;
    private final SkillService skillService;
    private final String profileName;
    private final String profileTagline;
    private final String profileAbout;
    private final String profileAboutDetail;
    private final String profileEmail;
    private final String profilePhone;
    private final String profileGithub;
    private final String profileLinkedin;
    private final String profileResumeUrl;
    private final String profilePhoto;

    public HomeController(ProjectService projectService,
                          SkillService skillService,
                          @Value("${app.profile.name}") String profileName,
                          @Value("${app.profile.tagline}") String profileTagline,
                          @Value("${app.profile.about:}") String profileAbout,
                          @Value("${app.profile.about-detail:}") String profileAboutDetail,
                          @Value("${app.profile.email:}") String profileEmail,
                          @Value("${app.profile.phone:}") String profilePhone,
                          @Value("${app.profile.github:}") String profileGithub,
                          @Value("${app.profile.linkedin:}") String profileLinkedin,
                          @Value("${app.profile.resume-url:}") String profileResumeUrl,
                          @Value("${app.profile.photo:}") String profilePhoto) {
        this.projectService = projectService;
        this.skillService = skillService;
        this.profileName = profileName;
        this.profileTagline = profileTagline;
        this.profileAbout = profileAbout;
        this.profileAboutDetail = profileAboutDetail;
        this.profileEmail = profileEmail;
        this.profilePhone = profilePhone;
        this.profileGithub = profileGithub;
        this.profileLinkedin = profileLinkedin;
        this.profileResumeUrl = profileResumeUrl;
        this.profilePhoto = profilePhoto;
    }

    @GetMapping("/")
    public String home(Model model) {
        populateModel(model);
        return "index";
    }

    private void populateModel(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("skills", skillService.findAll());
        model.addAttribute("profileName", profileName);
        model.addAttribute("profileTagline", profileTagline);
        model.addAttribute("profileAbout", profileAbout);
        model.addAttribute("profileAboutDetail", profileAboutDetail);
        model.addAttribute("profileEmail", profileEmail);
        model.addAttribute("profilePhone", profilePhone);
        model.addAttribute("profileGithub", profileGithub);
        model.addAttribute("profileLinkedin", profileLinkedin);
        model.addAttribute("profileResumeUrl", profileResumeUrl);
        model.addAttribute("profilePhoto", profilePhoto);
    }
}