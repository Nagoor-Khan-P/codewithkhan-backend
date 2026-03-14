package com.codewithkhan.api.controller;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.payload.request.DailyLeetcodeRequest;
import com.codewithkhan.api.payload.response.MessageResponse;
import com.codewithkhan.api.service.DailyLeetcodeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/daily-leetcode")
public class DailyLeetcodeController {

    @Autowired
    private DailyLeetcodeService dailyLeetcodeService;

    // Publicly accessible daily problems
    @GetMapping
    public ResponseEntity<List<DailyLeetcode>> getAllDailyProblems() {
        return ResponseEntity.ok(dailyLeetcodeService.getAllDailyProblems());
    }

    // Admin only can post new daily leetcode problem
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> postDailyProblem(@Valid @RequestBody DailyLeetcodeRequest request) {
        try {
            DailyLeetcode problem = dailyLeetcodeService.postDailyProblem(request);
            return new ResponseEntity<>(problem, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }
}
