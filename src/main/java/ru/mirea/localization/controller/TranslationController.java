package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.entity.Translation;
import ru.mirea.localization.entity.TranslationStatus;
import ru.mirea.localization.repository.TermRepository;
import ru.mirea.localization.service.TranslationService;

@Controller
@RequestMapping("/terms/{termId}/translations")
@RequiredArgsConstructor
public class TranslationController {
    private final TranslationService translationService;
    private final TermRepository termRepository;

    @GetMapping
    public String list(@PathVariable Long termId, Model model) {
        Term term = termRepository.findById(termId).orElseThrow();
        model.addAttribute("term", term);
        model.addAttribute("translations", translationService.findByTermId(termId));
        model.addAttribute("newTranslation", new Translation());
        model.addAttribute("statuses", TranslationStatus.values());
        return "translations";
    }

    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Long termId, @PathVariable Long id, 
                               @RequestParam TranslationStatus status) {
        translationService.changeStatus(id, status);
        return "redirect:/terms/" + termId + "/translations";
    }
}