package com.codewithkhan.api.service;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.payload.request.DailyLeetcodeRequest;

import java.util.List;

public interface DailyLeetcodeService {
    List<DailyLeetcode> getAllDailyProblems();
    DailyLeetcode postDailyProblem(DailyLeetcodeRequest request);
}
