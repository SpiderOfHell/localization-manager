package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.service.TermService;

@Controller
@RequestMapping("/projects/{projectId}/terms")
@RequiredArgsConstructor
public class TermController {
    private final TermService termService;
    private final ProjectRepository projectRepository;

    @GetMapping
    public String list(@PathVariable Long projectId, Model model) {
        Project project = projectRepository.findById(projectId).orElseThrow();
        model.addAttribute("project", project);
        model.addAttribute("terms", termService.findByProject(projectId));
        model.addAttribute("newTerm", new Term());
        return "terms";
    }

    @PostMapping
    public String create(@PathVariable Long projectId, @ModelAttribute Term term) {
        term.setProject(projectRepository.findById(projectId).orElseThrow());
        termService.save(term);
        return "redirect:/projects/" + projectId + "/terms";
    }
}