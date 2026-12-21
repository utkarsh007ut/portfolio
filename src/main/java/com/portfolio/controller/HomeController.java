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

    public HomeController(ProjectService projectService,
                          SkillService skillService,
                          @Value("${app.profile.name}") String profileName,
                          @Value("${app.profile.tagline}") String profileTagline) {
        this.projectService = projectService;
        this.skillService = skillService;
        this.profileName = profileName;
        this.profileTagline = profileTagline;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("skills", skillService.findAll());
        model.addAttribute("profileName", profileName);
        model.addAttribute("profileTagline", profileTagline);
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
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("skills", skillService.findAll());
        model.addAttribute("profileName", profileName);
        model.addAttribute("profileTagline", profileTagline);
        if (bindingResult.hasErrors()) {
            return "index";
        }
        redirectAttributes.addFlashAttribute("contactSuccess", true);
        return "redirect:/";
    }
}