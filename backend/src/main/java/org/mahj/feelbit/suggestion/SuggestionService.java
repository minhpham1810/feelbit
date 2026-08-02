package org.mahj.feelbit.suggestion;

import org.mahj.feelbit.mood.MoodEntry;
import org.mahj.feelbit.mood.MoodService;
import org.mahj.feelbit.suggestion.dto.SuggestionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SuggestionService {

    private static final Logger log = LoggerFactory.getLogger(SuggestionService.class);

    private final SuggestionRepository suggestionRepository;
    private final MoodService moodService;
    private final GeminiClient geminiClient;

    public SuggestionService(SuggestionRepository suggestionRepository,
                             MoodService moodService,
                             GeminiClient geminiClient) {
        this.suggestionRepository = suggestionRepository;
        this.moodService = moodService;
        this.geminiClient = geminiClient;
    }

    /**
     * Returns a cached suggestion if one exists for this entry;
     * otherwise calls Gemini and persists the result.
     */
    @Transactional
    public SuggestionResponse getOrCreate(String username, Long entryId) {
        MoodEntry entry = moodService.getOwnedEntry(username, entryId);

        return suggestionRepository.findByMoodEntry(entry)
                .map(s -> new SuggestionResponse(entryId, s.getContent()))
                .orElseGet(() -> {
                    String content;
                    try {
                        content = geminiClient.generateSuggestion(entry);
                    } catch (Exception e) {
                        log.warn("Gemini call failed for entry {}: {}", entryId, e.getMessage());
                        content = "Take a moment to breathe. Your feelings are valid, "
                                + "and small steps count too.";
                    }
                    suggestionRepository.save(new Suggestion(entry, content));
                    return new SuggestionResponse(entryId, content);
                });
    }
}
