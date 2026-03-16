package com.codewithkhan.api.controller;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.payload.request.DailyLeetcodeRequest;
import com.codewithkhan.api.payload.response.DailyLeetcodeProgressResponse;
import com.codewithkhan.api.payload.response.StreakResponse;
import com.codewithkhan.api.security.services.UserDetailsImpl;
import com.codewithkhan.api.service.DailyLeetcodeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/daily-leetcode")
public class DailyLeetcodeController {

    @Autowired
    private DailyLeetcodeService dailyLeetcodeService;

    // Publicly accessible daily problems
    @GetMapping
    public ResponseEntity<Page<DailyLeetcode>> getDailyProblems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(dailyLeetcodeService.getDailyProblems(page, size));
    }

    // Publicly accessible specific problem by id
    @GetMapping("/{id}")
    public ResponseEntity<DailyLeetcode> getDailyProblemById(@PathVariable UUID id) {
        return ResponseEntity.ok(dailyLeetcodeService.getDailyProblemById(id));
    }

    // Admin only can post new daily leetcode problem
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DailyLeetcode> postDailyProblem(@Valid @RequestBody DailyLeetcodeRequest request) {
        DailyLeetcode problem = dailyLeetcodeService.postDailyProblem(request);
        return new ResponseEntity<>(problem, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DailyLeetcode> updateDailyProblem(@PathVariable UUID id, @Valid @RequestBody DailyLeetcodeRequest request) {
        return ResponseEntity.ok(dailyLeetcodeService.updateDailyProblem(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteDailyProblem(@PathVariable UUID id) {
        dailyLeetcodeService.deleteDailyProblem(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{problemId}/toggle")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<Void> toggleProgress(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable UUID problemId,
            @RequestParam boolean completed) {
        dailyLeetcodeService.toggleProgress(userDetails.getId(), problemId, completed);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/streak")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<StreakResponse> getStreak(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(dailyLeetcodeService.getLongestAndCurrentStreak(userDetails.getId()));
    }

    @GetMapping("/progress")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<Page<DailyLeetcodeProgressResponse>> getUserProgress(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(dailyLeetcodeService.getUserProgress(userDetails.getId(), page, size));
    }
}
