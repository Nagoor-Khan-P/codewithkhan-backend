package com.codewithkhan.api.controller;

import com.codewithkhan.api.entity.Blind75Problem;
import com.codewithkhan.api.entity.UserBlind75Progress;
import com.codewithkhan.api.payload.request.Blind75ProblemRequest;
import com.codewithkhan.api.payload.request.ProgressUpdateRequest;
import com.codewithkhan.api.payload.response.Blind75ProgressResponse;
import com.codewithkhan.api.security.services.UserDetailsImpl;
import com.codewithkhan.api.service.Blind75Service;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/blind75")
public class Blind75Controller {

    @Autowired
    private Blind75Service blind75Service;

    // Publicly accessible list of problems
    @GetMapping("/problems")
    public ResponseEntity<List<Blind75Problem>> getAllProblems() {
        return ResponseEntity.ok(blind75Service.getAllProblems());
    }

    // Admin only can add problems
    @PostMapping("/problems")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Blind75Problem> addProblem(@Valid @RequestBody Blind75ProblemRequest request) {
        Blind75Problem problem = blind75Service.addProblem(request);
        return new ResponseEntity<>(problem, HttpStatus.CREATED);
    }

    // Admin only can update a problem
    @PutMapping("/problems/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Blind75Problem> updateProblem(
            @PathVariable UUID id,
            @Valid @RequestBody Blind75ProblemRequest request) {
        Blind75Problem updatedProblem = blind75Service.updateProblem(id, request);
        return ResponseEntity.ok(updatedProblem);
    }

    // Admin only can delete a problem
    @DeleteMapping("/problems/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteProblem(@PathVariable UUID id) {
        blind75Service.deleteProblem(id);
        return ResponseEntity.noContent().build();
    }

    // Authenticated user tracking their progress
    @GetMapping("/progress")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<List<Blind75ProgressResponse>> getUserProgress(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(blind75Service.getUserProgress(userDetails.getId()));
    }

    @PostMapping("/progress/{problemId}")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<UserBlind75Progress> updateProgress(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable UUID problemId,
            @Valid @RequestBody ProgressUpdateRequest request) {
        
        UserBlind75Progress progress = blind75Service.updateProgress(userDetails.getId(), problemId, request);
        return ResponseEntity.ok(progress);
    }
}
