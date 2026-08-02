package org.mahj.feelbit.mood;

import org.mahj.feelbit.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MoodEntryRepository extends JpaRepository<MoodEntry, Long> {

    Page<MoodEntry> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);

    @Query("SELECT m.emojiScore AS score, COUNT(m) AS count FROM MoodEntry m " +
           "WHERE m.user = :user GROUP BY m.emojiScore")
    List<ScoreCount> countByUserGroupByScore(@Param("user") User user);

    interface ScoreCount {
        short getScore();
        long getCount();
    }
}
