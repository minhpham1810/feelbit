package org.mahj.feelbit.suggestion;

import org.mahj.feelbit.suggestion.dto.SuggestionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @PostMapping("/mood/{entryId}")
    public ResponseEntity<SuggestionResponse> forEntry(
            @PathVariable Long entryId,
            @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(suggestionService.getOrCreate(user.getUsername(), entryId));
    }
}
