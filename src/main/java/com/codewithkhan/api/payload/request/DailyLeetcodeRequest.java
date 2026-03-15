package com.codewithkhan.api.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DailyLeetcodeRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String difficulty;

    private String leetcodeUrl;

    private String videoUrl;

    private String intuition;

    private String solutionCode;
}
