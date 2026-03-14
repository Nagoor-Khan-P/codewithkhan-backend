package com.codewithkhan.api.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProgressUpdateRequest {
    @NotBlank
    private String status; // TODO, DOING, SOLVED

    private String notes;
}
