package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.entity.Translation;
import ru.mirea.localization.entity.TranslationStatus;
import ru.mirea.localization.repository.LanguageRepository;
import ru.mirea.localization.repository.TermRepository;
import ru.mirea.localization.service.TranslationService;

@Controller
@RequestMapping("/terms/{termId}/translations")
@RequiredArgsConstructor
public class TranslationController {
    private final TranslationService translationService;
    private final TermRepository termRepository;
    private final LanguageRepository languageRepository;

    @GetMapping
    public String list(@PathVariable Long termId, Model model) {
        Term term = termRepository.findById(termId).orElseThrow();
        model.addAttribute("term", term);
        model.addAttribute("translations", translationService.findByTermId(termId));
        model.addAttribute("statuses", TranslationStatus.values());
        model.addAttribute("languages", languageRepository.findAll());
        return "translations";
    }

    @PostMapping
    public String create(@PathVariable Long termId,
                        @RequestParam Long languageId,
                        @RequestParam String value,
                        RedirectAttributes redirectAttributes) {
        try {
            Term term = termRepository.findById(termId).orElseThrow();
            Translation translation = new Translation();
            translation.setTerm(term);
            translation.setLanguage(languageRepository.findById(languageId).orElseThrow());
            translation.setValue(value);
            translationService.save(translation);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/terms/" + termId + "/translations";
    }

    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Long termId, @PathVariable Long id, 
                               @RequestParam TranslationStatus status) {
        translationService.changeStatus(id, status);
        return "redirect:/terms/" + termId + "/translations";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long termId, @PathVariable Long id) {
       translationService.deleteById(id);
       return "redirect:/terms/" + termId + "/translations";
    }
}