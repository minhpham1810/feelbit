package org.mahj.feelbit.mood.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateMoodRequest(
        @Min(1) @Max(5) int emojiScore,
        @Size(max = 6) List<@Size(max = 50) String> triggers,
        @Size(max = 10_000) String journalText
) {}
