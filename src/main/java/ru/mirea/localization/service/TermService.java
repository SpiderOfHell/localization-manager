package ru.mirea.localization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.repository.TermRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TermService {
    private final TermRepository termRepository;
    private final ProjectRepository projectRepository;

    public List<Term> findByProject(Long projectId) {
        return termRepository.findByProjectId(projectId);
    }

    public Term save(Term term) {
        if (termRepository.existsByProjectIdAndKey(term.getProject().getId(), term.getKey())) {
            throw new IllegalArgumentException("Термин с таким ключом уже существует в проекте");
            }
            return termRepository.save(term);
        }
        public void deleteById(Long id) { termRepository.deleteById(id); }
        public long calculateProjectProgress(Long projectId) {
        List<Term> terms = termRepository.findByProjectId(projectId);
        if (terms.isEmpty()) return 0;
        long translatedTerms = terms.stream()
                .filter(t -> !t.getTranslations().isEmpty())
                .count();
        return (translatedTerms * 100) / terms.size();
    }
}