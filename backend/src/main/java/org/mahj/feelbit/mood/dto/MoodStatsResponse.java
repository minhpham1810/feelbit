package org.mahj.feelbit.mood.dto;

import java.util.Map;

public record MoodStatsResponse(Map<Integer, Long> scoreDistribution, long totalEntries) {}
