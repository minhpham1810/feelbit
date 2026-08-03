package feelbit.mood;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import feelbit.user.User;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "mood_entries")
public class MoodEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "emoji_score", nullable = false)
    private short emojiScore;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "triggers")
    private List<String> triggers = List.of();

    @Column(name = "journal_text", columnDefinition = "TEXT")
    private String journalText;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected MoodEntry() {}

    public MoodEntry(User user, int emojiScore, List<String> triggers, String journalText) {
        this.user = user;
        this.emojiScore = (short) emojiScore;
        this.triggers = triggers;
        this.journalText = journalText;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public int getEmojiScore() { return emojiScore; }
    public List<String> getTriggers() { return triggers; }
    public String getJournalText() { return journalText; }
    public Instant getCreatedAt() { return createdAt; }
}
