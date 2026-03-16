package com.codewithkhan.api.payload.request;

import com.codewithkhan.api.entity.ProblemStatus;
import lombok.Data;

@Data
public class ProgressUpdateRequest {
    private ProblemStatus status;
    private String notes;
}
