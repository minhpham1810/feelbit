package org.mahj.feelbit.mood;

import jakarta.validation.Valid;
import org.mahj.feelbit.mood.dto.CreateMoodRequest;
import org.mahj.feelbit.mood.dto.MoodEntryResponse;
import org.mahj.feelbit.mood.dto.MoodStatsResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/moods")
public class MoodController {

    private final MoodService moodService;

    public MoodController(MoodService moodService) {
        this.moodService = moodService;
    }

    @PostMapping
    public ResponseEntity<MoodEntryResponse> create(
            @Valid @RequestBody CreateMoodRequest req,
            @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moodService.create(user.getUsername(), req));
    }

    @GetMapping
    public ResponseEntity<Page<MoodEntryResponse>> history(
            @AuthenticationPrincipal UserDetails user,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(moodService.history(user.getUsername(), pageable));
    }

    @GetMapping("/stats")
    public ResponseEntity<MoodStatsResponse> stats(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(moodService.stats(user.getUsername()));
    }
}
