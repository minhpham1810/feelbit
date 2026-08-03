package feelbit.mood;

import java.util.Map;

public record MoodStatsResponse(Map<Integer, Long> scoreDistribution, long totalEntries) {}
