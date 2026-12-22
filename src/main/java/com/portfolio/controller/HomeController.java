package com.portfolio.controller;

import com.portfolio.model.ContactForm;
import com.portfolio.service.ProjectService;
import com.portfolio.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private final ProjectService projectService;
    private final SkillService skillService;
    private final String profileName;
    private final String profileTagline;
    private final String profileAbout;
    private final String profileAboutDetail;
    private final String profileEmail;
    private final String profileGithub;
    private final String profileLinkedin;
    private final String profileResumeUrl;

    public HomeController(ProjectService projectService,
                          SkillService skillService,
                          @Value("${app.profile.name}") String profileName,
                          @Value("${app.profile.tagline}") String profileTagline,
                          @Value("${app.profile.about:}") String profileAbout,
                          @Value("${app.profile.about-detail:}") String profileAboutDetail,
                          @Value("${app.profile.email:}") String profileEmail,
                          @Value("${app.profile.github:}") String profileGithub,
                          @Value("${app.profile.linkedin:}") String profileLinkedin,
                          @Value("${app.profile.resume-url:}") String profileResumeUrl) {
        this.projectService = projectService;
        this.skillService = skillService;
        this.profileName = profileName;
        this.profileTagline = profileTagline;
        this.profileAbout = profileAbout;
        this.profileAboutDetail = profileAboutDetail;
        this.profileEmail = profileEmail;
        this.profileGithub = profileGithub;
        this.profileLinkedin = profileLinkedin;
        this.profileResumeUrl = profileResumeUrl;
    }

    @GetMapping("/")
    public String home(Model model) {
        populateModel(model);
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "index";
    }

    @PostMapping("/contact")
    public String submitContact(@Valid @ModelAttribute("contactForm") ContactForm contactForm,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        populateModel(model);
        if (bindingResult.hasErrors()) {
            return "index";
        }
        redirectAttributes.addFlashAttribute("contactSuccess", true);
        return "redirect:/";
    }

    private void populateModel(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("skills", skillService.findAll());
        model.addAttribute("profileName", profileName);
        model.addAttribute("profileTagline", profileTagline);
        model.addAttribute("profileAbout", profileAbout);
        model.addAttribute("profileAboutDetail", profileAboutDetail);
        model.addAttribute("profileEmail", profileEmail);
        model.addAttribute("profileGithub", profileGithub);
        model.addAttribute("profileLinkedin", profileLinkedin);
        model.addAttribute("profileResumeUrl", profileResumeUrl);
    }
}