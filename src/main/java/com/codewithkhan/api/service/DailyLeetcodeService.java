package com.codewithkhan.api.service;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.payload.request.DailyLeetcodeRequest;
import com.codewithkhan.api.payload.response.DailyLeetcodeProgressResponse;
import com.codewithkhan.api.payload.response.StreakResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface DailyLeetcodeService {
    Page<DailyLeetcode> getDailyProblems(int page, int size);
    DailyLeetcode getDailyProblemById(java.util.UUID id);
    DailyLeetcode postDailyProblem(DailyLeetcodeRequest request);
    void toggleProgress(UUID userId, UUID problemId, boolean completed);
    StreakResponse getLongestAndCurrentStreak(UUID userId);
    Page<DailyLeetcodeProgressResponse> getUserProgress(UUID userId, int page, int size);
    DailyLeetcode updateDailyProblem(UUID id, DailyLeetcodeRequest request);
    void deleteDailyProblem(UUID id);
}
