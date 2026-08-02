package org.mahj.feelbit.mood.dto;

import java.time.Instant;
import java.util.List;

public record MoodEntryResponse(
        Long id,
        int emojiScore,
        List<String> triggers,
        String journalText,
        Instant createdAt
) {}
