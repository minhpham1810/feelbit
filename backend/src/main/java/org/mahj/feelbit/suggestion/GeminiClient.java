package org.mahj.feelbit.suggestion;

import org.mahj.feelbit.mood.MoodEntry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * Calls the Gemini API to generate an empathetic wellness suggestion
 * for a given mood entry. Replaces Suggestion.java from the original JavaFX app.
 */
@Component
public class GeminiClient {

    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private final WebClient webClient;
    private final String apiKey;
    private final String model;

    public GeminiClient(WebClient.Builder builder,
                        @Value("${app.gemini.base-url}") String baseUrl,
                        @Value("${app.gemini.api-key}") String apiKey,
                        @Value("${app.gemini.model}") String model) {
        this.webClient = builder.baseUrl(baseUrl).build();
        this.apiKey = apiKey;
        this.model = model;
    }

    public String generateSuggestion(MoodEntry entry) {
        String prompt = buildPrompt(entry);
        Map<String, Object> body = Map.of(
                "contents", List.of(Map.of(
                        "parts", List.of(Map.of("text", prompt)))));

        @SuppressWarnings("unchecked")
        Map<String, Object> response = webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/{model}:generateContent")
                        .queryParam("key", apiKey)
                        .build(model))
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .timeout(TIMEOUT)
                .block();

        return extractText(response);
    }

    @SuppressWarnings("unchecked")
    private String extractText(Map<String, Object> response) {
        try {
            var candidates = (List<Map<String, Object>>) response.get("candidates");
            var content = (Map<String, Object>) candidates.get(0).get("content");
            var parts = (List<Map<String, Object>>) content.get("parts");
            return (String) parts.get(0).get("text");
        } catch (Exception e) {
            throw new IllegalStateException("Unexpected Gemini response shape", e);
        }
    }

    private String buildPrompt(MoodEntry entry) {
        String triggers = entry.getTriggers().isEmpty()
                ? "none specified"
                : String.join(", ", entry.getTriggers());
        return """
                A user rated their mood %d/5.
                Triggers: %s.
                Journal entry: \"%s\"
                Provide a brief, empathetic wellness suggestion in 2-3 sentences.
                Do not provide medical advice or diagnoses.
                """.formatted(entry.getEmojiScore(), triggers, entry.getJournalText());
    }
}
