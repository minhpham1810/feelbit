package org.mahj.feelbit.suggestion;

import org.mahj.feelbit.mood.MoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {
    Optional<Suggestion> findByMoodEntry(MoodEntry moodEntry);
}
