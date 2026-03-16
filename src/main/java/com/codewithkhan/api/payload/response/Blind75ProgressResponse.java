package com.codewithkhan.api.payload.response;

import com.codewithkhan.api.entity.Blind75Problem;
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
public class Blind75ProgressResponse {
    private Blind75Problem problem;
    private ProblemStatus status;
    private String notes;
    private Instant lastUpdated;
}
