package com.codewithkhan.api.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Blind75ProblemRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String difficulty;

    @NotBlank
    private String topic;

    private String leetcodeUrl;
    
    private String videoUrl;
}
