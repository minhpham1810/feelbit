package org.mahj.feelbit.mood;

import org.mahj.feelbit.mood.dto.CreateMoodRequest;
import org.mahj.feelbit.mood.dto.MoodEntryResponse;
import org.mahj.feelbit.mood.dto.MoodStatsResponse;
import org.mahj.feelbit.user.User;
import org.mahj.feelbit.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MoodService {

    private final MoodEntryRepository moodEntryRepository;
    private final UserRepository userRepository;

    public MoodService(MoodEntryRepository moodEntryRepository, UserRepository userRepository) {
        this.moodEntryRepository = moodEntryRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public MoodEntryResponse create(String username, CreateMoodRequest req) {
        User user = loadUser(username);
        List<String> triggers = req.triggers() == null ? List.of() : req.triggers();
        String journal = req.journalText() == null ? "" : req.journalText();
        MoodEntry saved = moodEntryRepository.save(
                new MoodEntry(user, req.emojiScore(), triggers, journal));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<MoodEntryResponse> history(String username, Pageable pageable) {
        return moodEntryRepository.findByUserOrderByCreatedAtDesc(loadUser(username), pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public MoodStatsResponse stats(String username) {
        Map<Integer, Long> distribution = new HashMap<>();
        for (int i = 1; i <= 5; i++) distribution.put(i, 0L);

        long total = 0;
        for (MoodEntryRepository.ScoreCount row :
                moodEntryRepository.countByUserGroupByScore(loadUser(username))) {
            distribution.put((int) row.getScore(), row.getCount());
            total += row.getCount();
        }
        return new MoodStatsResponse(distribution, total);
    }

    @Transactional(readOnly = true)
    public MoodEntry getOwnedEntry(String username, Long entryId) {
        MoodEntry entry = moodEntryRepository.findById(entryId)
                .orElseThrow(() -> new IllegalArgumentException("Mood entry not found"));
        if (!entry.getUser().getUsername().equals(username)) {
            throw new SecurityException("Entry does not belong to this user");
        }
        return entry;
    }

    private User loadUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    private MoodEntryResponse toResponse(MoodEntry e) {
        return new MoodEntryResponse(
                e.getId(), e.getEmojiScore(), e.getTriggers(), e.getJournalText(), e.getCreatedAt());
    }
}
