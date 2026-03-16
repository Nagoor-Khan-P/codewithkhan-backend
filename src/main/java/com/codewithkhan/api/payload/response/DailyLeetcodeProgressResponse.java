package com.codewithkhan.api.payload.response;

import com.codewithkhan.api.entity.DailyLeetcode;
import com.codewithkhan.api.entity.ProblemStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyLeetcodeProgressResponse {
    private DailyLeetcode problem;
    private ProblemStatus status;
    private Instant completedAt;
}
