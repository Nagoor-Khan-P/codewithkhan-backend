package com.codewithkhan.api.service.impl;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.exception.ResourceNotFoundException;
import com.codewithkhan.api.payload.request.DailyLeetcodeRequest;
import com.codewithkhan.api.repository.DailyLeetcodeRepository;
import com.codewithkhan.api.service.DailyLeetcodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailyLeetcodeServiceImpl implements DailyLeetcodeService {

    @Autowired
    private DailyLeetcodeRepository dailyLeetcodeRepository;

    @Override
    public List<DailyLeetcode> getAllDailyProblems() {
        return dailyLeetcodeRepository.findAllByOrderByDatePostedDesc();
    }

    @Override
    public DailyLeetcode postDailyProblem(DailyLeetcodeRequest request) {
        LocalDate today = LocalDate.now();
        
        // Check if there's already a problem posted today
        dailyLeetcodeRepository.findByDatePosted(today).ifPresent(problem -> {
            throw new RuntimeException("A problem is already posted for today");
        });

        DailyLeetcode problem = DailyLeetcode.builder()
                .title(request.getTitle())
                .difficulty(request.getDifficulty())
                .leetcodeUrl(request.getLeetcodeUrl())
                .videoUrl(request.getVideoUrl())
                .datePosted(today)
                .build();

        return dailyLeetcodeRepository.save(problem);
    }
}
