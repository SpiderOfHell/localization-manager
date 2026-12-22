package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.mirea.localization.service.TranslationService;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TmController {
    private final TranslationService TranslationService;

    @GetMapping("/tm")
    public String search(@RequestParam(required = false) String query, Model model) {
        if (query != null && !query.trim().isEmpty()) {
            model.addAttribute("results", TranslationService.searchTranslations(query));
        }
        model.addAttribute("query", query);
        return "tm";
    }
}