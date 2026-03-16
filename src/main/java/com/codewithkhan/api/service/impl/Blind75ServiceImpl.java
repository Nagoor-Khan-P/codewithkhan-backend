package com.codewithkhan.api.service.impl;

import com.codewithkhan.api.entity.Blind75Problem;
import com.codewithkhan.api.entity.User;
import com.codewithkhan.api.entity.UserBlind75Progress;
import com.codewithkhan.api.entity.ProblemStatus;
import com.codewithkhan.api.exception.ResourceNotFoundException;
import com.codewithkhan.api.payload.request.Blind75ProblemRequest;
import com.codewithkhan.api.payload.request.ProgressUpdateRequest;
import com.codewithkhan.api.payload.response.Blind75ProgressResponse;
import com.codewithkhan.api.repository.Blind75ProblemRepository;
import com.codewithkhan.api.repository.UserBlind75ProgressRepository;
import com.codewithkhan.api.repository.UserRepository;
import com.codewithkhan.api.service.Blind75Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class Blind75ServiceImpl implements Blind75Service {

    @Autowired
    private Blind75ProblemRepository problemRepository;

    @Autowired
    private UserBlind75ProgressRepository progressRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Blind75Problem> getAllProblems() {
        return problemRepository.findAllByOrderBySequenceNumberAsc();
    }

    @Override
    public Blind75Problem addProblem(Blind75ProblemRequest request) {
        Blind75Problem problem = Blind75Problem.builder()
                .sequenceNumber(request.getSequenceNumber())
                .title(request.getTitle())
                .difficulty(request.getDifficulty())
                .topics(request.getTopics())
                .leetcodeUrl(request.getLeetcodeUrl())
                .videoUrl(request.getVideoUrl())
                .build();
        return problemRepository.save(problem);
    }

    @Override
    public Blind75Problem updateProblem(UUID id, Blind75ProblemRequest request) {
        Blind75Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + id));

        problem.setSequenceNumber(request.getSequenceNumber());
        problem.setTitle(request.getTitle());
        problem.setDifficulty(request.getDifficulty());
        problem.setTopics(request.getTopics());
        problem.setLeetcodeUrl(request.getLeetcodeUrl());
        problem.setVideoUrl(request.getVideoUrl());

        return problemRepository.save(problem);
    }

    @Override
    public void deleteProblem(UUID id) {
        Blind75Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + id));
        problemRepository.delete(problem);
    }

    @Override
    public List<Blind75ProgressResponse> getUserProgress(UUID userId) {
        List<Blind75Problem> allProblems = problemRepository.findAllByOrderBySequenceNumberAsc();
        List<UserBlind75Progress> userProgress = progressRepository.findByUserId(userId);
        
        Map<UUID, UserBlind75Progress> progressMap = userProgress.stream()
                .collect(Collectors.toMap(p -> p.getProblem().getId(), p -> p));

        return allProblems.stream()
                .map(problem -> {
                    UserBlind75Progress progress = progressMap.get(problem.getId());
                    return Blind75ProgressResponse.builder()
                            .problem(problem)
                            .status(progress != null ? progress.getStatus() : ProblemStatus.NOT_SOLVED)
                            .notes(progress != null ? progress.getNotes() : null)
                            .lastUpdated(progress != null ? progress.getLastUpdated() : null)
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public UserBlind75Progress updateProgress(UUID userId, UUID problemId, ProgressUpdateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Blind75Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));

        Optional<UserBlind75Progress> existingProgress = progressRepository.findByUserIdAndProblemId(userId, problemId);

        UserBlind75Progress progress;
        if (existingProgress.isPresent()) {
            progress = existingProgress.get();
            progress.setStatus(request.getStatus());
            progress.setNotes(request.getNotes());
            progress.setLastUpdated(Instant.now());
        } else {
            progress = UserBlind75Progress.builder()
                    .user(user)
                    .problem(problem)
                    .status(request.getStatus())
                    .notes(request.getNotes())
                    .lastUpdated(Instant.now())
                    .build();
        }

        return progressRepository.save(progress);
    }
}
