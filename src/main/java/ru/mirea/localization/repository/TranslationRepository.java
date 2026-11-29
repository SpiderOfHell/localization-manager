package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.localization.entity.Translation;
import java.util.List;

public interface TranslationRepository extends JpaRepository<Translation, Long> {
    List<Translation> findByTermId(Long termId);
}