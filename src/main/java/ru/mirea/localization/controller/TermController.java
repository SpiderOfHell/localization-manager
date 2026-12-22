package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.service.TermService;

import java.util.List;

@Controller
@RequestMapping("/projects/{projectId}/terms")
@RequiredArgsConstructor
public class TermController {
    private final TermService termService;
    private final ProjectRepository projectRepository;

    @GetMapping
    public String list(@PathVariable Long projectId, Model model) {
        Project project = projectRepository.findById(projectId).orElseThrow();
        List<Term> terms = termService.findByProject(projectId);

        long progress = termService.calculateProjectProgress(projectId);

        model.addAttribute("project", project);
        model.addAttribute("terms", terms);
        model.addAttribute("progress", progress);
        model.addAttribute("newTerm", new Term());
        return "terms";
    }

    @PostMapping
    public String create(@PathVariable Long projectId,
                        @ModelAttribute Term term,
                        RedirectAttributes redirectAttributes) {
        try {
            term.setProject(projectRepository.findById(projectId).orElseThrow());
            termService.save(term);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/projects/" + projectId + "/terms";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long projectId, @PathVariable Long id) {
       termService.deleteById(id);
       return "redirect:/projects/" + projectId + "/terms";
    }
}