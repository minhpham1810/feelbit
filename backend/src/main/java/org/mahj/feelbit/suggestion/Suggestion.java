package org.mahj.feelbit.suggestion;

import jakarta.persistence.*;
import org.mahj.feelbit.mood.MoodEntry;

import java.time.Instant;

@Entity
@Table(name = "suggestions")
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mood_entry_id", nullable = false)
    private MoodEntry moodEntry;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Suggestion() {}

    public Suggestion(MoodEntry moodEntry, String content) {
        this.moodEntry = moodEntry;
        this.content = content;
    }

    public Long getId() { return id; }
    public MoodEntry getMoodEntry() { return moodEntry; }
    public String getContent() { return content; }
    public Instant getCreatedAt() { return createdAt; }
}
