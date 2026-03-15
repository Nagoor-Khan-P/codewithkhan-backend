package com.codewithkhan.api.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Blind75ProblemRequest {
    private Integer sequenceNumber;

    @NotBlank
    private String title;

    @NotBlank
    private String difficulty;

    private java.util.List<String> topics;

    private String leetcodeUrl;
    
    private String videoUrl;
}
