package com.codewithkhan.api.service;

import com.codewithkhan.api.entity.Blind75Problem;
import com.codewithkhan.api.entity.UserBlind75Progress;
import com.codewithkhan.api.payload.request.Blind75ProblemRequest;
import com.codewithkhan.api.payload.request.ProgressUpdateRequest;
import com.codewithkhan.api.payload.response.Blind75ProgressResponse;

import java.util.List;
import java.util.UUID;

public interface Blind75Service {
    List<Blind75Problem> getAllProblems();
    Blind75Problem addProblem(Blind75ProblemRequest request);
    Blind75Problem updateProblem(UUID id, Blind75ProblemRequest request);
    void deleteProblem(UUID id);
    List<Blind75ProgressResponse> getUserProgress(UUID userId);
    UserBlind75Progress updateProgress(UUID userId, UUID problemId, ProgressUpdateRequest request);
}
